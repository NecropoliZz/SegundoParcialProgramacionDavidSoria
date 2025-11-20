/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.GestionadorJson;
import models.Robot;

/**
 * FXML Controller class
 *
 * @author necro
 */
public class ViewController<T extends Robot> implements Initializable {
     @FXML
    private ListView<T> ListViewRobots;
    @FXML
    private Button btnAñadir;
    @FXML
    private Button btnModificar;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnVer;
    
    private List<T> ListaRobots;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
         this.ListaRobots = (List<T>) GestionadorJson.leerLista("robots.json", Robot.class);
       actualizarListView();
    }    
    @FXML
    private void eliminar(ActionEvent a){
        T seleccionado = this.ListViewRobots.getSelectionModel().getSelectedItem();
        if (seleccionado != null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            
            alert.setTitle("Confirmar eliminacion");
            alert.setHeaderText("Estas seguro que desea eliminar el robot: " + seleccionado.getNombre());
            alert.setContentText(seleccionado.toString());
            
            Optional<ButtonType> resultado = alert.showAndWait();
            
            if(resultado.isPresent() && resultado.get() == ButtonType.OK){
                this.ListaRobots.remove(seleccionado);
                guardarDatos();
                this.actualizarListView();
            }
        }
    }
    
    @FXML
    private void añadir(ActionEvent a){
        this.AbrirFormulario(null);
    }
    
    private void actualizarListView(){
        this.ListViewRobots.getItems().clear();
        this.ListViewRobots.getItems().addAll(this.ListaRobots);
    }
    
    private void AbrirFormulario(T robot){
         try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("../views/formulario.fxml"));
            
            Scene scene = new Scene(loader.load());
            
            FormularioController controller = loader.getController();
            
            controller.setRobot(robot);
            
            Stage stage = new Stage();
            
            
            stage.initModality(Modality.APPLICATION_MODAL);
            
            stage.setScene(scene);
            
            stage.showAndWait();
      
            T resultado = (T) controller.getRobot();
        
        if (resultado != null) {
            if (robot == null) {
               
                if (!this.ListaRobots.contains(resultado)) {
                    this.ListaRobots.add(resultado);
                } else {
                    
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Robot duplicado");
                    alert.setContentText("Ya existe un robot con ese codigo ");
                    alert.show();
                }
            } else {
                
                int index = this.ListaRobots.indexOf(robot);
                this.ListaRobots.set(index, resultado);
            }
            
            actualizarListView();
            guardarDatos(); 
        }
        
    } catch (Exception e) {
        e.printStackTrace();
    }
    }
    
    private void guardarDatos() {
        GestionadorJson.guardarLista("robots.json", ListaRobots);
    }
    
    @FXML
    private void modificar(ActionEvent a){
        T seleccionado = this.ListViewRobots.getSelectionModel().getSelectedItem();
        if (seleccionado != null){
            this.AbrirFormulario(seleccionado);
        }
    }
    @FXML
private void verEnergiaBaja(ActionEvent a) {
    
    List<Robot> robotsBajaEnergia = new ArrayList<>();
    for(T elem : this.ListaRobots){
        if(elem.getValorEnergia() < 20){
            robotsBajaEnergia.add(elem);
        }
    }
    
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("../views/EnergiaBaja.fxml"));
        Scene scene = new Scene(loader.load());
        
        EnergiaBajaController controller = loader.getController();
        controller.setRobotsBajaEnergia(robotsBajaEnergia);
        
        Stage stage = new Stage();
        stage.setTitle("Robots con Energia Baja (< 20)");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(scene);
        stage.show();
        
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}

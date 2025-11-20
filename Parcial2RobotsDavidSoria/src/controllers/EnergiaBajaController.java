/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import models.GestionadorCSV;
import models.Robot;

/**
 * FXML Controller class
 *
 * @author necro
 */
public class EnergiaBajaController implements Initializable {

   @FXML
    private ListView<Robot> listViewRobotsBajaEnergia;
    @FXML
    private Button btnGuardarCSV;
    
    private List<Robot> robotsBajaEnergia;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       this.robotsBajaEnergia = new ArrayList<>();
    }    
    public void setRobotsBajaEnergia(List<Robot> robots) {
        this.robotsBajaEnergia = robots;
        actualizarListView();
    }
    
    private void actualizarListView() {
        listViewRobotsBajaEnergia.getItems().clear();
        listViewRobotsBajaEnergia.getItems().addAll(robotsBajaEnergia);
    }
    @FXML
    private void guardarCSV(ActionEvent a) {
        
        try {
            GestionadorCSV.guardar("robots_baja_energia.csv", robotsBajaEnergia);
            
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Guardado exitoso");
            alert.setHeaderText("Archivo CSV generado");
            alert.setContentText("Los robots con baja energia se guardaron en robots_baja_energia.csv ");
            alert.show();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("No se pudo guardar el archivo");
            alert.setContentText(e.getMessage());
            alert.show();
        }
    }
    
}

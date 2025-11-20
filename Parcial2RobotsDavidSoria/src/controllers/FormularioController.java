/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.NumeroSerieInvalidoException;
import models.Robot;
import models.RobotDomestico;
import models.RobotIndustrial;
import models.ValorEnergiaInvalidoException;

/**
 * FXML Controller class
 *
 * @author necro
 */
public class FormularioController implements Initializable {
    @FXML
    private ComboBox<String> cmbTipo;
    @FXML
    private TextField txtCantidadTareas;
    @FXML
    private TextField txtCapacidadCarga;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtValorEnergia;
    @FXML
    private TextField txtNumeroSerie;
    @FXML
    private Button btnConfirmar;
    @FXML
    private Button btnCancelar;
    
    private Robot robot;
    private boolean confirmado;
  
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       cmbTipo.getItems().addAll("Robot Domestico", "Robot Industrial");
        
        cmbTipo.setOnAction(e -> mostrarCamposEspecificos());
        
        ocultarTodosLosCamposEspecificos();
    }    
    public Robot getRobot() {
        return this.confirmado ? this.robot : null;
    }

    public void setRobot(Robot robot) {
        this.robot = robot;
        if(robot != null){
            this.txtNumeroSerie.setText(String.valueOf(robot.getNumeroSerie()));
            this.txtNumeroSerie.setDisable(true);
            this.txtNombre.setText(robot.getNombre());
            this.txtValorEnergia.setText(String.valueOf(robot.getValorEnergia()));
            
            if (robot instanceof RobotDomestico) {
                cmbTipo.setValue("Robot Domestico");
                txtCantidadTareas.setText(String.valueOf(((RobotDomestico)robot).getCantidadTareas()));
            } else if (robot instanceof RobotIndustrial) {
                cmbTipo.setValue("Robot Industrial");
                txtCapacidadCarga.setText(String.valueOf(((RobotIndustrial)robot).getCapacidadCarga()));
            }
            cmbTipo.setDisable(true); 
            mostrarCamposEspecificos();
        }
    }
    
    @FXML
    private void confirmar(){
        try{
            String tipo = cmbTipo.getValue();
            if (tipo == null || tipo.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Validacion");
                alert.setHeaderText("Tipo de robot no seleccionado");
                alert.setContentText("Por favor, seleccione el tipo de robot");
                alert.show();
                return; 
            }
        } catch(Exception e){
            
        }
        
        try {
            String nombre = txtNombre.getText().trim();
            String valorEnergiaString = txtValorEnergia.getText().trim();
            String numeroSerieString = txtNumeroSerie.getText().trim();
            
            if(nombre.isEmpty() || valorEnergiaString.isEmpty() || numeroSerieString.isEmpty()){
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Validacion");
                alert.setHeaderText("Campos obligatorios vacios");
                alert.setContentText("Por favor, complete todos los campos obligatorios");
                alert.show();
                return;
            }
            
            int numeroSerie = Integer.parseInt(numeroSerieString);
            int valorEnergia = Integer.parseInt(valorEnergiaString);
            
            
            validarNumeroSerie(numeroSerie);
            validarValorEnergia(valorEnergia);
            
            String tipo = cmbTipo.getValue();
            
            switch(tipo) {
                case "Robot Domestico":
                    int cantidadTareas = Integer.parseInt(txtCantidadTareas.getText());
                    this.robot = new RobotDomestico(cantidadTareas, nombre, valorEnergia, numeroSerie);
                    break;
                case "Robot Industrial":
                    double capacidadCarga = Double.parseDouble(txtCapacidadCarga.getText());
                    this.robot = new RobotIndustrial(capacidadCarga, nombre, valorEnergia, numeroSerie);
                    break;
            }
            
            this.confirmado = true;
            cerrarVentana();
            
        } catch (NumeroSerieInvalidoException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error de validacion");
            alert.setHeaderText("Numero de serie invalido");
            alert.setContentText(e.getMessage());
            alert.show();
        } catch (ValorEnergiaInvalidoException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error de validacion");
            alert.setHeaderText("Valor de energia invalido");
            alert.setContentText(e.getMessage());
            alert.show();
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error de validacion");
            alert.setHeaderText("Formato incorrecto");
            alert.setContentText("Por favor, ingrese valores numericos validos");
            alert.show();
        }
    }
    
    private void validarNumeroSerie(int numeroSerie) throws NumeroSerieInvalidoException {
        if (numeroSerie <= 0) {
            throw new NumeroSerieInvalidoException("El numero de serie debe ser un valor positivo mayor que 0");
        }
    }
    
    private void validarValorEnergia(int valorEnergia) throws ValorEnergiaInvalidoException {
        if (valorEnergia < 0 || valorEnergia > 100) {
            throw new ValorEnergiaInvalidoException("El valor de energia debe estar en el rango de 0 a 100");
        }
    }
    
    private void mostrarCamposEspecificos() {
        ocultarTodosLosCamposEspecificos();
        
        String tipo = cmbTipo.getValue();
        if (tipo != null) {
            switch(tipo) {
                case "Robot Domestico":
                    txtCantidadTareas.setVisible(true);
                    txtCantidadTareas.setManaged(true);
                    break;
                case "Robot Industrial":
                    txtCapacidadCarga.setVisible(true);
                    txtCapacidadCarga.setManaged(true);
                    break;
            }
        }
    }
    
    private void ocultarTodosLosCamposEspecificos() {
        txtCantidadTareas.setVisible(false);
        txtCantidadTareas.setManaged(false);
        txtCapacidadCarga.setVisible(false);
        txtCapacidadCarga.setManaged(false);
    }
    
    private void cerrarVentana() {
        Stage stage = (Stage) btnConfirmar.getScene().getWindow();
        stage.close();
    }
    
    @FXML
    private void cancelar() {
        this.confirmado = false;
        cerrarVentana();
    }
}

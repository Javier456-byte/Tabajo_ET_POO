package cl.duoc.proyectoet.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class cafeteriaController {
    //pestaña de clientes
    @FXML public TextField txtRut;
    @FXML public TextField txtNombreCliente;
    @FXML public TextField txtTelefono;
    @FXML public TextField txtEmail;


    //acciones de clientes
    public void onGuardarCliente(ActionEvent actionEvent) {
    }
    public void onLimpiarCliente(ActionEvent actionEvent) {
    }
}

package cl.duoc.proyectoet.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class cafeteriaController {
    //pestaña de clientes
    @FXML public TextField txtRut;
    @FXML public TextField txtNombreCliente;
    @FXML public TextField txtTelefono;
    @FXML public TextField txtEmail;


    //tabla y columnas de clientes
    @FXML public TableView tablaClientes;
    @FXML public TableColumn colRut;
    @FXML public TableColumn colNombre;
    @FXML public TableColumn colTelefono;
    @FXML public TableColumn colEmail;


    //pestaña de pedido
    public TextField txtCodigoPedido;
    public ComboBox cmbCliente;
    public TextField txtVariedad;
    public ComboBox cmbOrigen;
    public Spinner spnIntensidad;
    public ComboBox cmbTipoCafe;
    //cafe grano
    @FXML public TextField txtPesoGramos;
    @FXML public ComboBox cmbTueste;

    //cafe molido
    @FXML public TextField txtCantidadBolsas;
    @FXML public ComboBox cmbMolienda;

    //cafe capsula
    @FXML public TextField txtCantidadCajas;
    @FXML public ComboBox cmbCompatibilidad;


    //pestaña de gestion
    @FXML public TableView tablaPedidos;
    @FXML public TableColumn colPedCodigo;
    @FXML public TableColumn colPedCliente;
    @FXML public TableColumn colPedTipo;
    @FXML public TableColumn colPedVariedad;
    @FXML public TableColumn colPedEstado;
    @FXML public TableColumn colPedTotal;
    @FXML public TextArea txtResumenPedido;


    //acciones de clientes
    public void onGuardarCliente(ActionEvent actionEvent) {
    }
    public void onLimpiarCliente(ActionEvent actionEvent) {
    }

    //accion pedido
    public void onCambiarTipoCafe(ActionEvent actionEvent) {
    }
    public void onRegistrarPedido(ActionEvent actionEvent) {
    }
    public void onLimpiarPedido(ActionEvent actionEvent) {
    }

    //accion gestion
    public void onAvanzarEstado(ActionEvent actionEvent) {
    }
    public void onVerResumen(ActionEvent actionEvent) {
    }
}

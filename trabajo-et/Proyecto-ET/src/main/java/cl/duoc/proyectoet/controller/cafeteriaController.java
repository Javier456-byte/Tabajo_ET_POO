package cl.duoc.proyectoet.controller;

import cl.duoc.proyectoet.model.*;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class cafeteriaController {

    //listas
    private final ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();
    private final ObservableList<pedido> listaPedido = FXCollections.observableArrayList();

    //pestaña de clientes
    @FXML public TextField txtRut;
    @FXML public TextField txtNombreCliente;
    @FXML public TextField txtTelefono;
    @FXML public TextField txtEmail;


    //tabla y columnas de clientes
    @FXML public TableView<Cliente> tablaClientes;
    @FXML public TableColumn<Cliente, String> colRut;
    @FXML public TableColumn<Cliente, String> colNombre;
    @FXML public TableColumn<Cliente, Integer> colTelefono;
    @FXML public TableColumn<Cliente, String> colEmail;


    //pestaña de pedido
    public TextField txtCodigoPedido;
    public ComboBox<Cliente> cmbCliente;
    public TextField txtVariedad;
    public ComboBox<String> cmbOrigen;
    public Spinner<Integer> spnIntensidad;
    public ComboBox<String> cmbTipoCafe;
    //cafe grano
    @FXML public GridPane panelGrano;
    @FXML public TextField txtPesoGramos;
    @FXML public ComboBox<String> cmbTueste;

    //cafe molido
    @FXML public GridPane panelMolido;
    @FXML public TextField txtCantidadBolsas;
    @FXML public ComboBox<String> cmbMolienda;

    //cafe capsula
    @FXML public GridPane panelCapsulas;
    @FXML public TextField txtCantidadCajas;
    @FXML public ComboBox<String> cmbCompatibilidad;


    //pestaña de gestion
    @FXML public TableView<pedido> tablaPedidos;
    @FXML public TableColumn<pedido, String> colPedCodigo;
    @FXML public TableColumn<pedido, String> colPedCliente;
    @FXML public TableColumn<pedido, String> colPedTipo;
    @FXML public TableColumn<pedido, String> colPedVariedad;
    @FXML public TableColumn<pedido, String> colPedEstado;
    @FXML public TableColumn<pedido, Integer> colPedTotal;
    @FXML public TextArea txtResumenPedido;
    @FXML public Label lblMensaje;



    //accion pedido

    public void onRegistrarPedido(ActionEvent actionEvent) {
    }
    public void onLimpiarPedido(ActionEvent actionEvent) {
    }

    //accion gestion
    public void onAvanzarEstado(ActionEvent actionEvent) {
    }
    public void onVerResumen(ActionEvent actionEvent) {
    }

    @FXML
    public void Initialize(){
        configurarTablas();
        configurarControles();
    }

    private void configurarTablas(){
        colRut.setCellValueFactory((data -> new SimpleStringProperty(data.getValue().getRut())));
        colNombre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombreCompleto()));
        colTelefono.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getTelefono()).asObject());
        colEmail.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEmail()));
        tablaClientes.setItems(listaClientes);

        colPedCodigo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCodigo()));
        colPedCliente.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCliente().getNombreCompleto()));
        colPedTipo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCafe().Tipo()));
        colPedVariedad.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCafe().getNombreVariedad()));
        colPedEstado.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEstado()));
        colPedTotal.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().calcularPrecioTotal()).asObject());
        tablaPedidos.setItems(listaPedido);
    }

    private void configurarControles(){
        cmbCliente.setItems(listaClientes);
        cmbOrigen.setItems(FXCollections.observableArrayList(Cafe.getOrgienesValidos()));
        cmbTipoCafe.setItems(FXCollections.observableArrayList("Grano", "Molido", "Capsula"));
        cmbTueste.setItems(FXCollections.observableArrayList(Grano.getTuesteValido()));
        cmbMolienda.setItems(FXCollections.observableArrayList(molido.getMoliendaValida()));
        cmbCompatibilidad.setItems(FXCollections.observableArrayList(capsulas.getCompatibilidadValida()));

        spnIntensidad.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 5));

    }

    //acciones de clientes
    public void onGuardarCliente(ActionEvent actionEvent) throws ValidacionException {
        try {
            String rut = txtRut.getText();
            String nombre = txtNombreCliente.getText();
            String email = txtEmail.getText();

            int telefono;
            try {
                telefono = Integer.parseInt(txtTelefono.getText().trim());
            } catch (NumberFormatException e ){
                throw new ValidacionException("el telefono de ser solo de numeros");
            }

            Cliente clienteNuevo = new Cliente(rut, nombre, telefono, email);

            boolean existe = listaClientes.stream().anyMatch(c -> c.getRut().equalsIgnoreCase(clienteNuevo.getRut()));

            if(existe){
                throw new ValidacionException("ya hay un cliente con este rut" + rut);
            }
            listaClientes.add(clienteNuevo);
            onLimpiarCliente();
            mostrarMensaje("cliente registrado" , false);
        }catch (ValidacionException e){
            mostrarMensaje(e.getMessage(), true);
        }
    }
    public void onLimpiarCliente(ActionEvent actionEvent) {
        txtRut.clear();
        txtNombreCliente.clear();
        txtTelefono.clear();
        txtEmail.clear();
    }

    //acciones del pedido
    public void onCambiarTipoCafe(ActionEvent actionEvent) {
        String tipo = cmbTipoCafe.getValue();

        boolean grano = "Grano".equals(tipo);
        boolean molido = "Molido".equals(tipo);
        boolean capsula = "Capsula".equals(tipo);

        panelGrano.setVisible(grano);
        panelGrano.setManaged(grano);

        panelMolido.setVisible(molido);
        panelMolido.setManaged(molido);

        panelCapsulas.setVisible(capsula);
        panelCapsulas.setManaged(capsula);
    }



    //mostrar los mensajes
    private void mostrarMensaje(String texto, boolean error){
        lblMensaje.setText(texto);
        lblMensaje.setStyle(error
                ? "-fx-text-fill: #C62828; -fx-font-weight: bold;"
                : "-fx-text-fill: #2E7D32; -fx-font-weight: bold;");
    }
}

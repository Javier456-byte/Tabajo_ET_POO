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

    //listas y gestor
    private gestorPedidos gestor = gestorPedidos.getInstancia();
    private ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();
    private ObservableList<pedido> listaPedidos = FXCollections.observableArrayList();

    private pedido pedidoEditar = null;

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


    @FXML
    public void initialize(){
        configurarTablas();
        configurarControles();
        cargarDatosIni();
    }

    public void cargarDatosIni()
    {
        try
        {
            gestor.cargarDatos();
            listaClientes.setAll(gestor.getClientes());
            listaPedidos.setAll(gestor.getPedidos());
            mostrarMensaje("datos de la bd", false);
        }catch (ValidacionException e)
        {
            mostrarMensaje(e.getMessage(), true);
        }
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
        tablaPedidos.setItems(listaPedidos);

        tablaPedidos.setRowFactory(tv -> new TableRow<pedido>(){
            @Override
            protected void updateItem(pedido item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null || item.getEstado() == null) {
                    setStyle("");
                    return;
                }
                String estado = item.getEstado().trim().toLowerCase();
                String colorFondo;
                if (estado.contains("pendiente") || estado.contains("recibido") || estado.contains("registrado")) {
                    // amarillo
                    colorFondo = "#FFF9C4";
                } else if (estado.contains("prepar") || estado.contains("proceso")) {
                    // naranja
                    colorFondo = "#FFE0B2";
                } else if (estado.contains("listo")) {
                    // celeste
                    colorFondo = "#BBDEFB";
                } else if (estado.contains("entregado")) {
                    // verde
                    colorFondo = "#C8E6C9";
                } else {
                    // gris
                    colorFondo = "#F5F5F5";
                }

                if (isSelected()) {
                    setStyle("-fx-background-color: " + colorFondo + "; -fx-border-color: #1565C0; -fx-border-width: 1.5; -fx-font-weight: bold;");
                } else {
                    setStyle("-fx-background-color: " + colorFondo + ";");
                }
            }
        });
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
    @FXML
    public void onGuardarCliente(ActionEvent actionEvent) throws ValidacionException {
        try {
            int telefono = parsearEntero(txtTelefono.getText(), "el telefono debe ser solo de numeros");
            Cliente nuevoCliente = new Cliente(txtRut.getText(), txtNombreCliente.getText(), telefono, txtEmail.getText());

            gestor.registrarCliente(nuevoCliente);
            listaClientes.setAll(gestor.getClientes());

            onLimpiarCliente();
            mostrarMensaje("cliente registrado", false);
        } catch (ValidacionException e) {
            mostrarMensaje(e.getMessage(), true);
        }
    }
    @FXML
    public void onLimpiarCliente() {
        txtRut.clear();
        txtNombreCliente.clear();
        txtTelefono.clear();
        txtEmail.clear();
    }

    //acciones del pedido
    @FXML
    public void onCambiarTipoCafe() {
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

    @FXML
    public void onRegistrarPedido(ActionEvent actionEvent)
    {
        try{
            Cafe cafe = cafeCrear();
            pedido nuevoPedido = new pedido(txtCodigoPedido.getText(), cmbCliente.getValue(), cafe);

            gestor.registrarPedido(nuevoPedido);
            listaPedidos.setAll(gestor.getPedidos());

            onLimpiarPedido();
            mostrarMensaje("pedido " + nuevoPedido.getCodigo() + "registrado, total " + nuevoPedido.calcularPrecioTotal(), false);
        }catch (ValidacionException e){
            mostrarMensaje(e.getMessage(), true);
        }
    }

    private Cafe cafeCrear() throws ValidacionException
    {
        String variedad = txtVariedad.getText();
        String origen = cmbOrigen.getValue();
        int intensidad = spnIntensidad.getValue();
        String tipo = cmbTipoCafe.getValue();

        if(tipo == null){
            throw new ValidacionException("el tipo de cade no puede estar vacio");
        }

        if(tipo.equals("Grano")){
            int peso = parsearEntero(txtPesoGramos.getText(), "el peso debe ser un numero entero");
            return new Grano(variedad, origen, intensidad, peso, cmbTueste.getValue());
        } else if (tipo.equals("Molido")) {
            int bolsas = parsearEntero(txtCantidadBolsas.getText(), "la cantidad de bolsas debe ser un numero entero");
            return new molido(variedad, origen, intensidad, bolsas, cmbMolienda.getValue());
        } else if (tipo.equals("Capsula")) {
            int cajas = parsearEntero(txtCantidadCajas.getText(), "las cajas deben estar en numero entero");
            return new capsulas(variedad, origen, intensidad, cajas, cmbCompatibilidad.getValue());
        }
        throw new ValidacionException("cafe no valido");
    }

    @FXML
    public void onLimpiarPedido()
    {
        txtCodigoPedido.clear();;
        cmbCliente.setValue(null);
        txtVariedad.clear();
        cmbOrigen.setValue(null);
        spnIntensidad.getValueFactory().setValue(5);
        cmbTipoCafe.setValue(null);

        txtPesoGramos.clear();
        cmbTueste.setValue(null);
        txtCantidadBolsas.clear();
        cmbMolienda.setValue(null);
        txtCantidadCajas.clear();
        cmbCompatibilidad.setValue(null);

        onCambiarTipoCafe();

        txtCodigoPedido.setDisable(false);
        pedidoEditar = null;
    }


    @FXML
    public void onAvanzarEstado(ActionEvent actionEvent)
    {
        pedido selleccion = tablaPedidos.getSelectionModel().getSelectedItem();
        if(selleccion == null)
        {
            mostrarMensaje("error selecione un pedido", true);
            return;
        }
        try
        {
            gestor.avansarEstado(selleccion.getCodigo());
            tablaPedidos.refresh();
            txtResumenPedido.setText(selleccion.generarResumenPedido());
            mostrarMensaje("pedido " + selleccion.getCodigo() + "esta " + selleccion.getEstado(), false);
        }catch (ValidacionException e)
        {
            mostrarMensaje(e.getMessage(), true);
        }
    }

    @FXML
    public void onVerResumen(ActionEvent actionEvent)
    {
        pedido seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if(seleccionado == null){
            mostrarMensaje("seleccione un pedido para verlo", true);
            return;
        }
        txtResumenPedido.setText(seleccionado.generarResumenPedido());
        mostrarMensaje("mostrando " + seleccionado.getCodigo(), false);
    }

    //mostrar los mensajes
    private void mostrarMensaje(String texto, boolean error){
        lblMensaje.setText(texto);
        lblMensaje.setStyle(error
                ? "-fx-text-fill: #C62828; -fx-font-weight: bold;"
                : "-fx-text-fill: #2E7D32; -fx-font-weight: bold;");
    }

    private int parsearEntero(String texto, String error) throws ValidacionException{
        try{
            return Integer.parseInt(texto.trim());
        }catch (NumberFormatException | NullPointerException e){
            throw new ValidacionException(error);
        }
    }

    public void onActualizarPedido(ActionEvent actionEvent)
    {
        if(pedidoEditar == null)
        {
            mostrarMensaje("seleciona un pedido primero", true);
            return;
        }
        try
        {
            Cafe cafeActualizar = cafeCrear();
            pedido pedidoActualizar = new pedido(pedidoEditar.getCodigo(), cmbCliente.getValue(), cafeActualizar);

            //estado antes de editar
            pedidoActualizar.setEstado(pedidoEditar.getEstado());

            gestor.actualizarPedido(pedidoActualizar);
            listaPedidos.setAll(gestor.getPedidos());
            tablaPedidos.refresh();

            onLimpiarPedido();
            mostrarMensaje("pedido" + pedidoActualizar.getCodigo() +"actualizado", false);
        }catch (ValidacionException e)
        {
            mostrarMensaje(e.getMessage(), true);
        }
    }

    public void onEditarPedido(ActionEvent actionEvent)
    {
        pedido seleccion = tablaPedidos.getSelectionModel().getSelectedItem();
        if(seleccion == null)
        {
            mostrarMensaje("la selleccion es nula", true);
            return;
        }
        pedidoEditar = seleccion;
        cargarEnFormulario(seleccion);
        txtCodigoPedido.setDisable(true);

        mostrarMensaje("editando el pedido, modifique elementos de pestaña 2", false);
    }
    public void cargarEnFormulario(pedido pedido)
    {
        txtCodigoPedido.setText(pedido.getCodigo());
        for(Cliente cliente : listaClientes)
        {
            if(cliente.getRut().equalsIgnoreCase(pedido.getCliente().getRut()))
            {
                cmbCliente.setValue(cliente);
                break;
            }
        }
        Cafe cafe = pedido.getCafe();
        txtVariedad.setText(cafe.getNombreVariedad());
        cmbOrigen.setValue(cafe.getOrigen());
        spnIntensidad.getValueFactory().setValue(cafe.getIntensidad());

        if(cafe instanceof Grano)
        {
            Grano grano = (Grano) cafe;
            cmbTipoCafe.setValue("Grano");
            onCambiarTipoCafe();
            txtPesoGramos.setText(String.valueOf(grano.getPesoGramos()));
            cmbTueste.setValue(grano.getTueste());
        } else if (cafe instanceof molido) {
            molido molido = (cl.duoc.proyectoet.model.molido) cafe;
            cmbTipoCafe.setValue("Molido");
            onCambiarTipoCafe();
            txtCantidadBolsas.setText(String.valueOf(molido.getCantidadBolsas()));
            cmbMolienda.setValue(molido.getMolienda());
        } else if (cafe instanceof capsulas) {
            capsulas capsula = (capsulas) cafe;
            cmbTipoCafe.setValue("Capsula");
            onCambiarTipoCafe();
            txtCantidadCajas.setText(String.valueOf(capsula.getCantidadCajas()));
            cmbCompatibilidad.setValue(capsula.getCompatibilidad());
        }
    }

    public void onEliminarPedido(ActionEvent actionEvent)
    {
        try {
            pedido selleccion = tablaPedidos.getSelectionModel().getSelectedItem();
            if (selleccion == null) {
                mostrarMensaje("selecciona un pedido primero", true);
                return;
            }
            gestor.eliminarPedido(selleccion);

            listaPedidos.setAll(gestor.getPedidos());
            onLimpiarPedido();
            txtResumenPedido.clear();
            mostrarMensaje("pedido eliminado", false);
        }catch (ValidacionException e)
        {
            mostrarMensaje("error validacion" + e.getMessage(), true);
        }
    }
}

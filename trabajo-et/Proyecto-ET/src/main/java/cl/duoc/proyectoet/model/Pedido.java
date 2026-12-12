package cl.duoc.proyectoet.model;

import java.time.LocalDateTime;

public abstract class Pedido implements IEtiquetable{
    // atributos
    private String codigo;
    private String nombreVariedad;
    private String origen;
    private int intensidad;
    private String estado;
    private final String fechaCreacion;
    private Cliente cliente;
    private Boolean descuentoAplicado;

    //getter

    public String getCodigo() {
        return codigo;
    }
    public String getNombreVariedad() {
        return nombreVariedad;
    }
    public String getOrigen() {
        return origen;
    }
    public int getIntensidad() {
        return intensidad;
    }
    public String getEstado() {
        return estado;
    }
    public String getFechaCreacion() {
        return fechaCreacion;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public Boolean IsdescuentoAplicado() {
        return descuentoAplicado;
    }

    //setter

    public void setCodigo(String codigo) throws ValidacionException {
        if(codigo == null || codigo.trim().isEmpty()){
            throw new ValidacionException("el codigo no puede estar vacio");
        }
        String cod = codigo.trim().toUpperCase();
        if(!cod.matches("^CAF-\\d{4}$")){
            throw new ValidacionException("el codigo debe tener el formato de CAF-xxxx");
        }
        this.codigo = cod;
    }

    public void setNombreVariedad(String nombreVariedad) throws ValidacionException{
        if(nombreVariedad == null || nombreVariedad.trim().isEmpty()){
            throw new ValidacionException("el nombre no puede estar vacio");
        }
        String nom = nombreVariedad.trim();
        if(nom.length() < 3 || nom.length() > 60) {
            throw new ValidacionException("el nombre no puede ser menor de 3 caracteres ni mayor a 60");
        }
        this.nombreVariedad = nom;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public void setIntensidad(int intensidad) throws ValidacionException {
        if(intensidad <= 0 || intensidad > 10){
            throw new ValidacionException("la intensidad debe estar entre 1 y 10");
        }
        this.intensidad = intensidad;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setCliente(Cliente cliente) throws ValidacionException {
        if(cliente == null){
            throw new ValidacionException("el cliente no puede estar vacio");
        }
        this.cliente = cliente;
    }

    public void setDescuentoAplicado(Boolean descuentoAplicado) {
        this.descuentoAplicado = descuentoAplicado;
    }

    public Pedido(String codigo, String nombreVariedad, String origen, int intensidad,  Cliente cliente)
            throws ValidacionException {
        this.setCodigo(codigo);
        this.setNombreVariedad(nombreVariedad);
        //this.setOrigen(origen);
        this.setIntensidad(intensidad);
        //this.estado = Estado.RECIBIDO
        this.fechaCreacion = LocalDateTime.now().toString();
        this.setCliente(cliente);
        //this.descuentoAplicado = false;
    }

    // metodos
    public abstract int calcularPrecioTotal();

    public abstract String Tipo();

    public abstract String DetalleEspecifico();

    //@Override
    //public abstract int estimarMinutosPreparacion();
}

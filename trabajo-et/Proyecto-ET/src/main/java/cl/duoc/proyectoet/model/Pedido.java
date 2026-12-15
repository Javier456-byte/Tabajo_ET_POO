package cl.duoc.proyectoet.model;

import java.util.List;

public class pedido {

    private static List<String> estadoValido = List.of("Recibido", "En preparación", "Listo", "Entregado");

    //atributos
    private String codigo;
    private Cliente cliente;
    private String estado;
    private Cafe cafe;

    private String validarCodigo(String codigo) throws ValidacionException{
        if (codigo == null || codigo.trim().isEmpty()){
            throw new ValidacionException("el codigo no puede estar vacio");
        }
        String cod = codigo.trim();
        if(!cod.matches("^CAF-\\d{4}$")){
            throw new ValidacionException("el codigo debe tener el formato CAF-XXXX");
        }
        return cod;
    }

    //getter
    public String getCodigo() {
        return codigo;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public String getEstado() {
        return estado;
    }
    public Cafe getCafe() {
        return cafe;
    }

    public static List<String> getEstadoValido() {
        return estadoValido;
    }

    //setter
    public void setCliente(Cliente cliente)throws ValidacionException {
        if(cliente == null ){
            throw new ValidacionException("el cliente no puede estar vacio");
        }
        this.cliente = cliente;
    }

    public void setCafe(Cafe cafe) throws ValidacionException {
        if(cafe == null){
            throw new ValidacionException("el cafe no puede esatr vacio");
        }
        this.cafe = cafe;
    }

    public void setEstado(String estado) {
        if(estado != null && !estado.trim().isEmpty())
        {
            this.estado = estado.trim();
        }
    }

    public void avanzarEstado() throws ValidacionException{
        int indiceActual = estadoValido.indexOf(this.estado);
        if(indiceActual >= estadoValido.size() - 1 ){
            throw new ValidacionException("el pedido ya fue entregado");
        }
        this.estado = estadoValido.get(indiceActual + 1);
    }

    // cosntructor

    public pedido(String codigo, Cliente cliente, Cafe cafe) throws ValidacionException {
        this.codigo = validarCodigo(codigo);
        this.setCliente(cliente);
        this.setCafe(cafe);
        this.estado = estadoValido.get(0);
    }

    //metodos
    public int calcularPrecioTotal(){
        int precioBase = cafe.calcularPrecioBase();
            TODO:
        return precioBase;
    }

    public String generarResumenPedido(){
        return "Código: " + codigo +
                "\nCliente: " + cliente.getNombreCompleto() +
                "\nEstado: " + estado +
                "\n" + cafe.generarEtiqueta() +
                "\nTotal a pagar: $" + calcularPrecioTotal();
    }
}

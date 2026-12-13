package cl.duoc.proyectoet.model;

public class pedido {
    //atributos
    private String codigo;
    private Cliente cliente;
    //private EstadoPedido estado;
    private Cafe cafe;

    //getter
    public String getCodigo() {
        return codigo;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public Cafe getCafe() {
        return cafe;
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
}

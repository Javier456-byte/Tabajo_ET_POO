package cl.duoc.proyectoet.model;

import java.util.ArrayList;
import java.util.List;

public class gestorPedidos
{
    private final List<Cliente> clientes;
    private final List<pedido> pedidos;

    public gestorPedidos()
    {
        this.clientes = new ArrayList<>();
        this.pedidos = new ArrayList<>();
    }

    //registro de los clientes
    public void registrarCliente(Cliente cliente) throws ValidacionException
    {
        if(cliente == null)
        {
            throw new ValidacionException("el cliente no puede ser nulo");
        }
        if(buscarClienteRut(cliente.getRut()) != null)
        {
            throw new ValidacionException("el rut del cliente ya existe");
        }
        clientes.add(cliente);
    }
    public Cliente buscarClienteRut(String rut)
    {
        if(rut == null) return null;
        String rutvalido = rut.trim().toUpperCase();
        for (Cliente cliente : clientes)
        {
            if(cliente.getRut().equalsIgnoreCase(rutvalido))
            {
                return cliente;
            }
        }
        return null;
    }

    public List<Cliente> getClientes()
    {
        return clientes;
    }

    //registro de pedidos}
    public void registrarPedido(pedido pedido) throws ValidacionException
    {
        if(pedido == null){
            throw new ValidacionException("el pedido no puede ser nulo");
        }
        if(buscarPedidoCodigo(pedido.getCodigo()) != null)
        {
            throw new ValidacionException("el codigo ya esta registrado");
        }
        pedidos.add(pedido);
    }

    public pedido buscarPedidoCodigo(String codigo)
    {
        if(codigo == null) return null;
        String codigoValido = codigo.trim().toUpperCase();
        for(pedido pedido : pedidos)
        {
         if(pedido.getCodigo().equalsIgnoreCase(codigoValido))
         {
             return pedido;
         }
        }
        return null;
    }

    public void avansarEstado(String codigo) throws ValidacionException
    {
        pedido pedido = buscarPedidoCodigo(codigo);
        if(pedido == null)
        {
            throw new ValidacionException("no se encontro el codigo");
        }
        pedido.avanzarEstado();
    }
    public List<pedido> getPedidos()
    {
        return pedidos;
    }
}

package cl.duoc.proyectoet.DAO;

import cl.duoc.proyectoet.model.pedido;

import java.util.List;

public interface pedidoDAO
{
    public List<pedido> cargarPedido() throws Exception;
    public void gusrdarPedido(pedido pedido) throws Exception;
    public void actualizarPedido(pedido pedido) throws Exception;
    public void borrarPedido(pedido pedido) throws Exception;
}

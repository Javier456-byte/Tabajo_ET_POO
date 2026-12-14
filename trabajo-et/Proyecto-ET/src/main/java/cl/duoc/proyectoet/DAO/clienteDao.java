package cl.duoc.proyectoet.DAO;

import cl.duoc.proyectoet.model.Cliente;

import java.util.List;

public interface clienteDao
{
    public List<Cliente> cargarClientes() throws Exception;
    public void guardarCliente(Cliente cliente) throws Exception;
}

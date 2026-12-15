package cl.duoc.proyectoet.model;

import cl.duoc.proyectoet.DAO.clienteDao;
import cl.duoc.proyectoet.DAO.clienteDaoMysql;
import cl.duoc.proyectoet.DAO.pedidoDAO;
import cl.duoc.proyectoet.DAO.pedidoDaoMysql;

import java.util.ArrayList;
import java.util.List;

public class gestorPedidos
{
    private static gestorPedidos instancia;
    private final List<Cliente> clientes;
    private final List<pedido> pedidos;
    private final clienteDao clienteDao;
    private final pedidoDAO pedidoDao;

    private static int max_pedidos = 5;


    public gestorPedidos()
    {
        this.clientes = new ArrayList<>();
        this.pedidos = new ArrayList<>();
        this.clienteDao = new clienteDaoMysql();
        this.pedidoDao = new pedidoDaoMysql();
    }

    public static synchronized gestorPedidos getInstancia() {
        if(instancia == null){
            instancia = new gestorPedidos();
        }
        return instancia;
    }

    public void cargarDatos() throws ValidacionException
    {
        try
        {
            clientes.clear();
            clientes.addAll(clienteDao.cargarClientes());

            pedidos.clear();
            pedidos.addAll(pedidoDao.cargarPedido());
        } catch (Exception e)
        {
            throw new ValidacionException("error al cargar los datos" + e.getMessage());
        }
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
        try
        {
            clienteDao.guardarCliente(cliente);
            clientes.add(cliente);
        }catch (Exception e)
        {
            throw new ValidacionException("error al guardad cliente en bd" + e.getMessage());
        }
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
        validarLimite(pedido.getCliente(), null);
        try
        {
            pedidoDao.gusrdarPedido(pedido);
            pedidos.add(pedido);
        }catch (Exception e)
        {
            throw new ValidacionException("error al guardar el pedido en bd" + e.getMessage());
        }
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
        try
        {
            pedidoDao.actualizarPedido(pedido);
        }catch (Exception e)
        {
            throw new ValidacionException("error al actualizar estado de bd" + e.getMessage());
        }
    }
    public List<pedido> getPedidos()
    {
        return pedidos;
    }

    public void actualizarPedido(pedido pedidoActu) throws ValidacionException
    {
        if(pedidoActu == null)
        {
            throw new ValidacionException("el pedido no puede ser nulo");
        }
        int ind = -1;
        for(int i = 0; i < pedidos.size(); i++)
        {
            if(pedidos.get(i).getCodigo().equalsIgnoreCase(pedidoActu.getCodigo()))
            {
                ind = i;
                break;
            }
        }
        if(ind == -1)
        {
            throw new ValidacionException("no se encontro el pedido");
        }
        validarLimite(pedidoActu.getCliente(), pedidoActu.getCodigo());
        try
        {
            pedidoDao.actualizarPedido(pedidoActu);
            pedidos.set(ind,pedidoActu);
        }catch (Exception e)
        {
            throw new ValidacionException("error al actualizar"+ e.getMessage());
        }
    }

    public void eliminarPedido(pedido pedido) throws ValidacionException
    {
        if(pedido == null)
        {
            throw new ValidacionException("el pedido esta nulo");
        }
        try
        {
            pedidoDao.borrarPedido(pedido);
            pedidos.remove(pedido);
        }catch (Exception e)
        {
            throw new ValidacionException("no se pudo eliminar de la bd"+ e.getMessage());
        }
    }

    private void validarLimite(Cliente cliente, String codigoPedidoExcluir) throws ValidacionException
    {
        if(cliente == null)
        {
            throw new ValidacionException("debe seleccionar un cliente");
        }
        int pedidoCliente = 0;
        for(pedido pedido : pedidos)
        {
            if(codigoPedidoExcluir != null && pedido.getCodigo().equalsIgnoreCase(codigoPedidoExcluir)){
                continue;
            }
            if(pedido.getCliente() != null && pedido.getCliente().getRut().equalsIgnoreCase(cliente.getRut())){
                pedidoCliente++;
            }
        }
        if(pedidoCliente >= max_pedidos){
            throw new ValidacionException("no se puede registrar el pedido el cliente: " + cliente.getNombreCompleto() + " ya alcanzo su limite de pedidos: " + max_pedidos);
        }
    }

}

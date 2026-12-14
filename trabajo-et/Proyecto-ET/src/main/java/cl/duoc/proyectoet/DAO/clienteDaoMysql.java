package cl.duoc.proyectoet.DAO;

import cl.duoc.proyectoet.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class clienteDaoMysql implements clienteDao
{
    @Override
    public void guardarCliente(Cliente cliente) throws Exception
    {
        try(Connection conexion = conexionBD.obtenConexion())
        {
            String sql = "INSERT INTO clientes (rut, nombre_completo, telefono, email) "
                    + "VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombreCompleto());
            ps.setInt(3, cliente.getTelefono());
            ps.setString(4, cliente.getEmail());

            ps.executeUpdate();

            conexion.close();
        }
    }

    @Override
    public List<Cliente> cargarClientes() throws Exception {
        List<Cliente> lista = new ArrayList<>();

        try(Connection conexion = conexionBD.obtenConexion()){
            String sql = "SELECT rut, nombre_completo, telefono, email "
                    + "FROM clientes ORDER BY nombre_completo ASC";

            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next())
            {
             String rut = rs.getString("rut");
             String nombre = rs.getString("nombre_completo");
             int telefono = rs.getInt("telefono");
             String email = rs.getString("email");

             Cliente cliente = new Cliente(rut, nombre, telefono, email);
             lista.add(cliente);
            }
            conexion.close();
        }
        return lista;
    }

}

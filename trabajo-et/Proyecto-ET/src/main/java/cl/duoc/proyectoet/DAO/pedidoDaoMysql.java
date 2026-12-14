package cl.duoc.proyectoet.DAO;

import cl.duoc.proyectoet.model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class pedidoDaoMysql implements pedidoDAO{
    @Override
    public List<pedido> cargarPedido() throws Exception {
        List<pedido> lista = new ArrayList<>();

        try(Connection conexion = conexionBD.obtenConexion()) {
            String sql = "SELECT * FROM pedidos ORDER BY codigo ASC";

            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next())
            {
                Cliente cliente = new Cliente(
                        rs.getString("cliente_rut"),
                        rs.getString("nombre_completo"),
                        rs.getInt("telefono"),
                        rs.getString("email")
                );

                String codigo = rs.getString("codigo");
                String estado = rs.getString("estado");
                String tipo = rs.getString("tipo_cafe");
                String variedad = rs.getString("nombre_variedad");
                String origen = rs.getString("origen");
                int intensidad = rs.getInt("intensidad");

                Cafe cafe;

                if("Grano".equalsIgnoreCase(tipo)){
                    int peso = rs.getObject("peso_gramos") != null ? rs.getInt("peso_gramos") : 250;
                    String tueste = rs.getString("tueste");
                    if(tueste == null || tueste.trim().isEmpty()){
                        tueste = "medio";
                    }
                    cafe = new molido(variedad, origen, intensidad, peso, tueste);

                }else if ("molido".equalsIgnoreCase(tipo)){
                    int bolsa = rs.getObject("cantidad_bolsas") != null ? rs.getInt("cantidad_bolsas") : 1;
                    String molienda = rs.getString("molienda");
                    if(molienda == null || molienda.trim().isEmpty()){
                        molienda = "medio";
                    }
                    cafe = new molido(variedad, origen, intensidad, bolsa, molienda);
                } else {
                    int cajas = rs.getObject("cantidad_cajas") != null ? rs.getInt("cantidad_cajas") : 1;
                    String compatibilidad = rs.getString("compatibilidad");
                    if(compatibilidad == null || compatibilidad.trim().isEmpty()){
                        compatibilidad = "Nespresso";
                    }
                    cafe = new capsulas(variedad, origen, intensidad, cajas, compatibilidad);
                }
                pedido pedido = new pedido(codigo, cliente, cafe);
                pedido.setEstado(estado);

                lista.add(pedido);
            }
            conexion.close();
        }
        return lista;
    }

    @Override
    public void gusrdarPedido(pedido pedido) throws Exception
    {
        try(Connection conexion = conexionBD.obtenConexion()){
            String sql = "INSERT INTO pedidos "
                    + "(codigo, cliente_rut, estado, tipo_cafe, nombre_variedad, origen, intensidad, "
                    + "peso_gramos, tueste, cantidad_bolsas, molienda, cantidad_cajas, compatibilidad) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        }
    }

    @Override
    public void actualizarPedido(pedido pedido) throws Exception {

    }

    @Override
    public void borrarPedido(pedido pedido) throws Exception {

    }
}

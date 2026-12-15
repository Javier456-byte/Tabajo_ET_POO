package cl.duoc.proyectoet.DAO;

import cl.duoc.proyectoet.model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class pedidoDaoMysql implements pedidoDAO{
    @Override
    public List<pedido> cargarPedido() throws Exception {
        List<pedido> lista = new ArrayList<>();

        try(Connection conexion = conexionBD.obtenConexion()) {
            String sql = " SELECT * FROM pedidos"
                    + " INNER JOIN clientes c ON  pedidos.cliente_rut = c.rut"
                    + " ORDER BY pedidos.codigo ASC";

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
                    cafe = new Grano(variedad, origen, intensidad, peso, tueste);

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

            PreparedStatement ps = conexion.prepareStatement(sql);

            Cafe cafe = pedido.getCafe();

            ps.setString(1, pedido.getCodigo());
            ps.setString(2, pedido.getCliente().getRut());
            ps.setString(3, pedido.getEstado());

            if (cafe instanceof Grano){
                ps.setString(4, "Grano");
                ps.setString(5, cafe.getNombreVariedad());
                ps.setString(6, cafe.getOrigen());
                ps.setInt(7,cafe.getIntensidad());
                ps.setInt(8, ((Grano) cafe).getPesoGramos());
                ps.setString(9, ((Grano) cafe).getTueste());
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.VARCHAR);
            } else if (cafe instanceof molido) {
                ps.setString(4, "molido");
                ps.setString(5, cafe.getNombreVariedad());
                ps.setString(6, cafe.getOrigen());
                ps.setInt(7, cafe.getIntensidad());
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.VARCHAR);
                ps.setInt(10, ((molido) cafe).getCantidadBolsas());
                ps.setString(11, ((molido) cafe).getMolienda());
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.VARCHAR);
            } else if (cafe instanceof capsulas) {
                ps.setString(4, "capsulas");
                ps.setString(5, cafe.getNombreVariedad());
                ps.setString(6, cafe.getOrigen());
                ps.setInt(7, cafe.getIntensidad());
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.VARCHAR);
                ps.setInt(12, ((capsulas) cafe).getCantidadCajas());
                ps.setString(13, ((capsulas) cafe).getCompatibilidad());
            }
            ps.executeUpdate();
            conexion.close();
        }
    }

    @Override
    public void actualizarPedido(pedido pedido) throws Exception
    {
        try (Connection conexion = conexionBD.obtenConexion())
        {
            String sql = "UPDATE pedidos SET cliente_rut = ?, estado = ?, tipo_cafe = ?, nombre_variedad = ?, "
                    + "origen = ?, intensidad = ?, peso_gramos = ?, tueste = ?, cantidad_bolsas = ?, molienda = ?, cantidad_cajas = ?, compatibilidad = ? "
                    + "WHERE codigo = ?";

            PreparedStatement ps = conexion.prepareStatement(sql);

            Cafe cafe = pedido.getCafe();
            ps.setString(1, pedido.getCliente().getRut());
            ps.setString(2, pedido.getEstado());

            if(cafe instanceof Grano){
                ps.setString(3, "Grano");
                ps.setString(4, cafe.getNombreVariedad());
                ps.setString(5, cafe.getOrigen());
                ps.setInt(6,cafe.getIntensidad());
                ps.setInt(7, ((Grano) cafe).getPesoGramos());
                ps.setString(8, ((Grano) cafe).getTueste());
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
            } else if (cafe instanceof molido) {
                ps.setString(3, "molido");
                ps.setString(4, cafe.getNombreVariedad());
                ps.setString(5, cafe.getOrigen());
                ps.setInt(6, cafe.getIntensidad());
                ps.setNull(7, Types.INTEGER);
                ps.setNull(8, Types.VARCHAR);
                ps.setInt(9, ((molido) cafe).getCantidadBolsas());
                ps.setString(10, ((molido) cafe).getMolienda());
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
            } else if (cafe instanceof capsulas) {
                ps.setString(3, "capsulas");
                ps.setString(4, cafe.getNombreVariedad());
                ps.setString(5, cafe.getOrigen());
                ps.setInt(6, cafe.getIntensidad());
                ps.setNull(7, Types.INTEGER);
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.VARCHAR);
                ps.setInt(11, ((capsulas) cafe).getCantidadCajas());
                ps.setString(12, ((capsulas) cafe).getCompatibilidad());
            }
            ps.setString(13, pedido.getCodigo());
            ps.executeUpdate();
            conexion.close();
        }
    }

    @Override
    public void borrarPedido(pedido pedido) throws Exception
    {
        try(Connection conexion = conexionBD.obtenConexion())
        {
            String sql = "DELETE FROM pedidos WHERE codigo = ?";
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, pedido.getCodigo());
            ps.executeUpdate();
            conexion.close();
        }
    }
}

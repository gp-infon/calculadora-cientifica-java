package modelo;

import dao.CRUD;
import dao.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminOperacionesDB extends Conexion implements CRUD {

    @Override
    public Object insertar(Object obj) {
        Connection conex = abrirConexion();
        Operaciones objOperacion = (Operaciones) obj;

        try {
            String sql = "INSERT INTO operaciones(nombre, simbolo, categoria, cantidad_operandos) VALUES(?,?,?,?)";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, objOperacion.getNombre());
                preparedStatement.setString(2, objOperacion.getSimbolo());
                preparedStatement.setString(3, objOperacion.getCategoria());
                preparedStatement.setInt(4, objOperacion.getCantidad_operandos());

                preparedStatement.execute();

                ResultSet rs = preparedStatement.getGeneratedKeys();
                while (rs.next()) {
                    objOperacion.setId_operacion(rs.getInt(1));
                }
            }
            System.out.println("La inserción de la operación fue exitosa.");
        } catch (Exception e) {
            System.out.println("Error al insertar la operación: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return objOperacion;
    }

    @Override
    public boolean actualizar(Object obj) {
        Operaciones objOperacion = (Operaciones) obj;
        boolean flag = false;
        Connection conex = abrirConexion();

        try {
            String sql = "UPDATE operaciones SET nombre=?, simbolo=?, categoria=?, cantidad_operandos=? WHERE id_operacion=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objOperacion.getNombre());
                preparedStatement.setString(2, objOperacion.getSimbolo());
                preparedStatement.setString(3, objOperacion.getCategoria());
                preparedStatement.setInt(4, objOperacion.getCantidad_operandos());
                preparedStatement.setInt(5, objOperacion.getId_operacion());

                int totalFilasAfectadas = preparedStatement.executeUpdate();
                if (totalFilasAfectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en la actualización de la operación: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public boolean eliminar(Object obj) {
        Operaciones objOperacion = (Operaciones) obj;
        boolean flag = false;
        Connection conex = abrirConexion();

        try {
            String sql = "DELETE FROM operaciones WHERE id_operacion=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objOperacion.getId_operacion());

                int totalFilasAfectadas = preparedStatement.executeUpdate();
                if (totalFilasAfectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar la operación: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public List<Object> listarTodo() {
        List<Object> rowsQuery = new ArrayList<>();
        Connection conex = abrirConexion();
        Operaciones objOperacion;

        try {
            String sql = "SELECT * FROM operaciones ORDER BY nombre ASC";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objOperacion = new Operaciones();
                    objOperacion.setId_operacion(resultSet.getInt("id_operacion"));
                    objOperacion.setNombre(resultSet.getString("nombre"));
                    objOperacion.setSimbolo(resultSet.getString("simbolo"));
                    objOperacion.setCategoria(resultSet.getString("categoria"));
                    objOperacion.setCantidad_operandos(resultSet.getInt("cantidad_operandos"));

                    rowsQuery.add(objOperacion);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return rowsQuery;
    }

    @Override
    public Object listarUno(Object obj) {
        Connection conex = abrirConexion();
        Operaciones objOperacion = (Operaciones) obj;

        try {
            String sql = "SELECT * FROM operaciones WHERE id_operacion = ?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objOperacion.getId_operacion());
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objOperacion.setNombre(resultSet.getString("nombre"));
                    objOperacion.setSimbolo(resultSet.getString("simbolo"));
                    objOperacion.setCategoria(resultSet.getString("categoria"));
                    objOperacion.setCantidad_operandos(resultSet.getInt("cantidad_operandos"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return objOperacion;
    }
}
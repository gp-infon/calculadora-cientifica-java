package modelo;

import dao.CRUD;
import dao.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class AdminUsuariosDB extends Conexion implements CRUD {

    @Override
    public Object insertar(Object obj) {
        Connection conex = abrirConexion();
        Usuarios objUsuario = (Usuarios) obj;

        try {
            String sql = "INSERT INTO usuarios(nombre_usuario, contrasena_hash, fecha_registro) VALUES(?,?,?)";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, objUsuario.getNombre_usuario());
                preparedStatement.setString(2, objUsuario.getContrasena_hash());

                if (objUsuario.getFecha_registro() != null) {
                    preparedStatement.setTimestamp(3, objUsuario.getFecha_registro());
                } else {
                    preparedStatement.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
                }

                preparedStatement.execute();

                ResultSet rs = preparedStatement.getGeneratedKeys();
                while (rs.next()) {
                    objUsuario.setId_usuario(rs.getInt(1));
                }
            }
            System.out.println("La inserción del usuario fue exitosa.");
        } catch (Exception e) {
            System.out.println("Error al insertar el usuario: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return objUsuario;
    }

    @Override
    public boolean actualizar(Object obj) {
        Usuarios objUsuario = (Usuarios) obj;
        boolean flag = false;
        Connection conex = abrirConexion();

        try {
            String sql = "UPDATE usuarios SET nombre_usuario=?, contrasena_hash=?, fecha_registro=? WHERE id_usuario=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objUsuario.getNombre_usuario());
                preparedStatement.setString(2, objUsuario.getContrasena_hash());
                preparedStatement.setTimestamp(3, objUsuario.getFecha_registro());
                preparedStatement.setInt(4, objUsuario.getId_usuario());

                int totalFilasAfectadas = preparedStatement.executeUpdate();
                if (totalFilasAfectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en la actualización del usuario: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public boolean eliminar(Object obj) {
        Usuarios objUsuario = (Usuarios) obj;
        boolean flag = false;
        Connection conex = abrirConexion();

        try {
            String sql = "DELETE FROM usuarios WHERE id_usuario=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objUsuario.getId_usuario());

                int totalFilasAfectadas = preparedStatement.executeUpdate();
                if (totalFilasAfectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar el usuario: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public List<Object> listarTodo() {
        List<Object> rowsQuery = new ArrayList<>();
        Connection conex = abrirConexion();
        Usuarios objUsuario;

        try {
            String sql = "SELECT * FROM usuarios ORDER BY nombre_usuario ASC";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objUsuario = new Usuarios();
                    objUsuario.setId_usuario(resultSet.getInt("id_usuario"));
                    objUsuario.setNombre_usuario(resultSet.getString("nombre_usuario"));
                    objUsuario.setContrasena_hash(resultSet.getString("contrasena_hash"));
                    objUsuario.setFecha_registro(resultSet.getTimestamp("fecha_registro"));

                    rowsQuery.add(objUsuario);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos de usuarios: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return rowsQuery;
    }

    @Override
    public Object listarUno(Object obj) {
        Connection conex = abrirConexion();
        Usuarios objUsuario = (Usuarios) obj;

        try {
            String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objUsuario.getId_usuario());
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objUsuario.setNombre_usuario(resultSet.getString("nombre_usuario"));
                    objUsuario.setContrasena_hash(resultSet.getString("contrasena_hash"));
                    objUsuario.setFecha_registro(resultSet.getTimestamp("fecha_registro"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos de usuarios: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return objUsuario;
    }
}
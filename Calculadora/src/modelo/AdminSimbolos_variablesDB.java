package modelo;

import dao.CRUD;
import dao.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminSimbolos_variablesDB extends Conexion implements CRUD {

    @Override
    public Object insertar(Object obj) {
        Connection conex = abrirConexion();
        Simbolos_variables objSimbolo = (Simbolos_variables) obj;

        try {
            String sql = "INSERT INTO simbolos_variables(identificador, tipo, valor_numerico) VALUES(?,?,?)";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, objSimbolo.getIdentificador());
                preparedStatement.setString(2, objSimbolo.getTipo());
                preparedStatement.setDouble(3, objSimbolo.getValor_numerico());

                preparedStatement.execute();

                ResultSet rs = preparedStatement.getGeneratedKeys();
                while (rs.next()) {
                    objSimbolo.setId_simbolo(rs.getInt(1));
                }
            }
            System.out.println("La inserción del símbolo o variable fue exitosa.");
        } catch (Exception e) {
            System.out.println("Error al insertar el símbolo o variable: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return objSimbolo;
    }

    @Override
    public boolean actualizar(Object obj) {
        Simbolos_variables objSimbolo = (Simbolos_variables) obj;
        boolean flag = false;
        Connection conex = abrirConexion();

        try {
            String sql = "UPDATE simbolos_variables SET identificador=?, tipo=?, valor_numerico=? WHERE id_simbolo=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objSimbolo.getIdentificador());
                preparedStatement.setString(2, objSimbolo.getTipo());
                preparedStatement.setDouble(3, objSimbolo.getValor_numerico());
                preparedStatement.setInt(4, objSimbolo.getId_simbolo());

                int totalFilasAfectadas = preparedStatement.executeUpdate();
                if (totalFilasAfectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en la actualización del símbolo o variable: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public boolean eliminar(Object obj) {
        Simbolos_variables objSimbolo = (Simbolos_variables) obj;
        boolean flag = false;
        Connection conex = abrirConexion();

        try {
            String sql = "DELETE FROM simbolos_variables WHERE id_simbolo=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objSimbolo.getId_simbolo());

                int totalFilasAfectadas = preparedStatement.executeUpdate();
                if (totalFilasAfectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar el símbolo o variable: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public List<Object> listarTodo() {
        List<Object> rowsQuery = new ArrayList<>();
        Connection conex = abrirConexion();
        Simbolos_variables objSimbolo;

        try {
            String sql = "SELECT * FROM simbolos_variables ORDER BY tipo ASC, identificador ASC";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objSimbolo = new Simbolos_variables();
                    objSimbolo.setId_simbolo(resultSet.getInt("id_simbolo"));
                    objSimbolo.setIdentificador(resultSet.getString("identificador"));
                    objSimbolo.setTipo(resultSet.getString("tipo"));
                    objSimbolo.setValor_numerico(resultSet.getDouble("valor_numerico"));

                    rowsQuery.add(objSimbolo);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos de símbolos y variables: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return rowsQuery;
    }

    @Override
    public Object listarUno(Object obj) {
        Connection conex = abrirConexion();
        Simbolos_variables objSimbolo = (Simbolos_variables) obj;

        try {
            String sql = "SELECT * FROM simbolos_variables WHERE id_simbolo = ?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objSimbolo.getId_simbolo());
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objSimbolo.setIdentificador(resultSet.getString("identificador"));
                    objSimbolo.setTipo(resultSet.getString("tipo"));
                    objSimbolo.setValor_numerico(resultSet.getDouble("valor_numerico"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos de símbolos y variables: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return objSimbolo;
    }
}
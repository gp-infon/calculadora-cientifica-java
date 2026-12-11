package modelo;

import dao.CRUD;
import dao.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class AdminHistorial_calculosDB extends Conexion implements CRUD {

    @Override
    public Object insertar(Object obj) {
        Connection conex = abrirConexion();
        Historial_calculos objHistorial = (Historial_calculos) obj;

        try {
            String sql = "INSERT INTO historial_calculos(expresion_completa, resultado_numerico, resultado_formateado, estado, fecha_operacion, id_usuario) VALUES(?,?,?,?,?,?)";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, objHistorial.getExpresion_completa());

                if (objHistorial.getResultado_numerico() != null) {
                    preparedStatement.setDouble(2, objHistorial.getResultado_numerico());
                } else {
                    preparedStatement.setNull(2, Types.DOUBLE);
                }

                preparedStatement.setString(3, objHistorial.getResultado_formateado());
                preparedStatement.setString(4, objHistorial.getEstado());

                if (objHistorial.getFecha_operacion() != null) {
                    preparedStatement.setTimestamp(5, objHistorial.getFecha_operacion());
                } else {
                    preparedStatement.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
                }

                preparedStatement.setInt(6, objHistorial.getId_usuario());

                preparedStatement.execute();

                ResultSet rs = preparedStatement.getGeneratedKeys();
                while (rs.next()) {
                    objHistorial.setId_calculo(rs.getInt(1));
                }
            }
            System.out.println("La inserción del cálculo en el historial fue exitosa.");
        } catch (Exception e) {
            System.out.println("Error al insertar en el historial: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return objHistorial;
    }

    @Override
    public boolean actualizar(Object obj) {
        Historial_calculos objHistorial = (Historial_calculos) obj;
        boolean flag = false;
        Connection conex = abrirConexion();

        try {
            String sql = "UPDATE historial_calculos SET expresion_completa=?, resultado_numerico=?, resultado_formateado=?, estado=?, fecha_operacion=?, id_usuario=? WHERE id_calculo=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objHistorial.getExpresion_completa());

                if (objHistorial.getResultado_numerico() != null) {
                    preparedStatement.setDouble(2, objHistorial.getResultado_numerico());
                } else {
                    preparedStatement.setNull(2, Types.DOUBLE);
                }

                preparedStatement.setString(3, objHistorial.getResultado_formateado());
                preparedStatement.setString(4, objHistorial.getEstado());
                preparedStatement.setTimestamp(5, objHistorial.getFecha_operacion());
                preparedStatement.setInt(6, objHistorial.getId_usuario());
                preparedStatement.setInt(7, objHistorial.getId_calculo());

                int totalFilasAfectadas = preparedStatement.executeUpdate();
                if (totalFilasAfectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en la actualización del historial: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public boolean eliminar(Object obj) {
        Historial_calculos objHistorial = (Historial_calculos) obj;
        boolean flag = false;
        Connection conex = abrirConexion();

        try {
            conex.setAutoCommit(false);

            String sqlDetalle = "DELETE FROM detalle_calculo WHERE historial_calculos_id_calculo=?";
            try (PreparedStatement psDetalle = conex.prepareStatement(sqlDetalle)) {
                psDetalle.setInt(1, objHistorial.getId_calculo());
                psDetalle.executeUpdate();
            }

            String sqlHistorial = "DELETE FROM historial_calculos WHERE id_calculo=?";
            try (PreparedStatement psHistorial = conex.prepareStatement(sqlHistorial)) {
                psHistorial.setInt(1, objHistorial.getId_calculo());

                int totalFilasAfectadas = psHistorial.executeUpdate();
                if (totalFilasAfectadas > 0) {
                    flag = true;
                }
            }

            conex.commit();
        } catch (SQLException e) {
            try {
                if (conex != null) {
                    conex.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Error al revertir la transacción: " + ex.getMessage());
            }
            System.out.println("Error al eliminar el registro del historial: " + e.getMessage());
        } finally {
            try {
                if (conex != null) {
                    conex.setAutoCommit(true);
                }
            } catch (SQLException ex) {
                System.out.println("Error al restaurar autoCommit: " + ex.getMessage());
            }
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public List<Object> listarTodo() {
        List<Object> rowsQuery = new ArrayList<>();
        Connection conex = abrirConexion();
        Historial_calculos objHistorial;

        try {
            String sql = "SELECT * FROM historial_calculos ORDER BY fecha_operacion DESC";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objHistorial = new Historial_calculos();
                    objHistorial.setId_calculo(resultSet.getInt("id_calculo"));
                    objHistorial.setExpresion_completa(resultSet.getString("expresion_completa"));

                    double resNum = resultSet.getDouble("resultado_numerico");
                    if (resultSet.wasNull()) {
                        objHistorial.setResultado_numerico(null);
                    } else {
                        objHistorial.setResultado_numerico(resNum);
                    }

                    objHistorial.setResultado_formateado(resultSet.getString("resultado_formateado"));
                    objHistorial.setEstado(resultSet.getString("estado"));
                    objHistorial.setFecha_operacion(resultSet.getTimestamp("fecha_operacion"));
                    objHistorial.setId_usuario(resultSet.getInt("id_usuario"));

                    rowsQuery.add(objHistorial);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos del historial: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return rowsQuery;
    }

    @Override
    public Object listarUno(Object obj) {
        Connection conex = abrirConexion();
        Historial_calculos objHistorial = (Historial_calculos) obj;

        try {
            String sql = "SELECT * FROM historial_calculos WHERE id_calculo = ?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objHistorial.getId_calculo());
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objHistorial.setExpresion_completa(resultSet.getString("expresion_completa"));

                    double resNum = resultSet.getDouble("resultado_numerico");
                    if (resultSet.wasNull()) {
                        objHistorial.setResultado_numerico(null);
                    } else {
                        objHistorial.setResultado_numerico(resNum);
                    }

                    objHistorial.setResultado_formateado(resultSet.getString("resultado_formateado"));
                    objHistorial.setEstado(resultSet.getString("estado"));
                    objHistorial.setFecha_operacion(resultSet.getTimestamp("fecha_operacion"));
                    objHistorial.setId_usuario(resultSet.getInt("id_usuario"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos del historial: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return objHistorial;
    }
}
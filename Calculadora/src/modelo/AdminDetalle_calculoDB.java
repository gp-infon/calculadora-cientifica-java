package modelo;

import dao.CRUD;
import dao.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class AdminDetalle_calculoDB extends Conexion implements CRUD {

    @Override
    public Object insertar(Object obj) {
        Connection conex = abrirConexion();
        Detalle_calculo objDetalle = (Detalle_calculo) obj;

        try {
            String sql = "INSERT INTO detalle_calculo(valor_literal, orden_secuencia, historial_calculos_id_calculo, operaciones_id_operacion, simbolos_variables_id_simbolo) VALUES(?,?,?,?,?)";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

                if (objDetalle.getValor_literal() != null) {
                    preparedStatement.setDouble(1, objDetalle.getValor_literal());
                } else {
                    preparedStatement.setNull(1, Types.DOUBLE);
                }

                preparedStatement.setInt(2, objDetalle.getOrden_secuencia());
                preparedStatement.setInt(3, objDetalle.getHistorial_calculos_id_calculo());

                if (objDetalle.getOperaciones_id_operacion() != null) {
                    preparedStatement.setInt(4, objDetalle.getOperaciones_id_operacion());
                } else {
                    preparedStatement.setNull(4, Types.INTEGER);
                }

                if (objDetalle.getSimbolos_variables_id_simbolo() != null) {
                    preparedStatement.setInt(5, objDetalle.getSimbolos_variables_id_simbolo());
                } else {
                    preparedStatement.setNull(5, Types.INTEGER);
                }

                preparedStatement.execute();

                ResultSet rs = preparedStatement.getGeneratedKeys();
                while (rs.next()) {
                    objDetalle.setId_detalle(rs.getInt(1));
                }
            }
            System.out.println("La inserción del detalle de cálculo fue exitosa.");
        } catch (Exception e) {
            System.out.println("Error al insertar el detalle de cálculo: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return objDetalle;
    }

    @Override
    public boolean actualizar(Object obj) {
        Detalle_calculo objDetalle = (Detalle_calculo) obj;
        boolean flag = false;
        Connection conex = abrirConexion();

        try {
            String sql = "UPDATE detalle_calculo SET valor_literal=?, orden_secuencia=?, historial_calculos_id_calculo=?, operaciones_id_operacion=?, simbolos_variables_id_simbolo=? WHERE id_detalle=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {

                if (objDetalle.getValor_literal() != null) {
                    preparedStatement.setDouble(1, objDetalle.getValor_literal());
                } else {
                    preparedStatement.setNull(1, Types.DOUBLE);
                }

                preparedStatement.setInt(2, objDetalle.getOrden_secuencia());
                preparedStatement.setInt(3, objDetalle.getHistorial_calculos_id_calculo());

                if (objDetalle.getOperaciones_id_operacion() != null) {
                    preparedStatement.setInt(4, objDetalle.getOperaciones_id_operacion());
                } else {
                    preparedStatement.setNull(4, Types.INTEGER);
                }

                if (objDetalle.getSimbolos_variables_id_simbolo() != null) {
                    preparedStatement.setInt(5, objDetalle.getSimbolos_variables_id_simbolo());
                } else {
                    preparedStatement.setNull(5, Types.INTEGER);
                }

                preparedStatement.setInt(6, objDetalle.getId_detalle());

                int totalFilasAfectadas = preparedStatement.executeUpdate();
                if (totalFilasAfectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en la actualización del detalle de cálculo: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public boolean eliminar(Object obj) {
        Detalle_calculo objDetalle = (Detalle_calculo) obj;
        boolean flag = false;
        Connection conex = abrirConexion();

        try {
            String sql = "DELETE FROM detalle_calculo WHERE id_detalle=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objDetalle.getId_detalle());

                int totalFilasAfectadas = preparedStatement.executeUpdate();
                if (totalFilasAfectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar el detalle de cálculo: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public List<Object> listarTodo() {
        List<Object> rowsQuery = new ArrayList<>();
        Connection conex = abrirConexion();
        Detalle_calculo objDetalle;

        try {
            String sql = "SELECT * FROM detalle_calculo ORDER BY historial_calculos_id_calculo ASC, orden_secuencia ASC";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objDetalle = new Detalle_calculo();
                    objDetalle.setId_detalle(resultSet.getInt("id_detalle"));

                    double valLit = resultSet.getDouble("valor_literal");
                    if (resultSet.wasNull()) {
                        objDetalle.setValor_literal(null);
                    } else {
                        objDetalle.setValor_literal(valLit);
                    }

                    objDetalle.setOrden_secuencia(resultSet.getInt("orden_secuencia"));
                    objDetalle.setHistorial_calculos_id_calculo(resultSet.getInt("historial_calculos_id_calculo"));

                    int idOp = resultSet.getInt("operaciones_id_operacion");
                    if (resultSet.wasNull()) {
                        objDetalle.setOperaciones_id_operacion(null);
                    } else {
                        objDetalle.setOperaciones_id_operacion(idOp);
                    }

                    int idSim = resultSet.getInt("simbolos_variables_id_simbolo");
                    if (resultSet.wasNull()) {
                        objDetalle.setSimbolos_variables_id_simbolo(null);
                    } else {
                        objDetalle.setSimbolos_variables_id_simbolo(idSim);
                    }

                    rowsQuery.add(objDetalle);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos del detalle de cálculo: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return rowsQuery;
    }

    @Override
    public Object listarUno(Object obj) {
        Connection conex = abrirConexion();
        Detalle_calculo objDetalle = (Detalle_calculo) obj;

        try {
            String sql = "SELECT * FROM detalle_calculo WHERE id_detalle = ?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objDetalle.getId_detalle());
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    double valLit = resultSet.getDouble("valor_literal");
                    if (resultSet.wasNull()) {
                        objDetalle.setValor_literal(null);
                    } else {
                        objDetalle.setValor_literal(valLit);
                    }

                    objDetalle.setOrden_secuencia(resultSet.getInt("orden_secuencia"));
                    objDetalle.setHistorial_calculos_id_calculo(resultSet.getInt("historial_calculos_id_calculo"));

                    int idOp = resultSet.getInt("operaciones_id_operacion");
                    if (resultSet.wasNull()) {
                        objDetalle.setOperaciones_id_operacion(null);
                    } else {
                        objDetalle.setOperaciones_id_operacion(idOp);
                    }

                    int idSim = resultSet.getInt("simbolos_variables_id_simbolo");
                    if (resultSet.wasNull()) {
                        objDetalle.setSimbolos_variables_id_simbolo(null);
                    } else {
                        objDetalle.setSimbolos_variables_id_simbolo(idSim);
                    }
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos del detalle de cálculo: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return objDetalle;
    }
}
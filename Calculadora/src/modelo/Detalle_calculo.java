package modelo;

public class Detalle_calculo {
    private int id_detalle;
    private Double valor_literal;
    private int orden_secuencia;
    private int historial_calculos_id_calculo;
    private Integer operaciones_id_operacion;
    private Integer simbolos_variables_id_simbolo;

    public Detalle_calculo() {
    }

    public Detalle_calculo(int id_detalle, Double valor_literal, int orden_secuencia, int historial_calculos_id_calculo, Integer operaciones_id_operacion, Integer simbolos_variables_id_simbolo) {
        this.id_detalle = id_detalle;
        this.valor_literal = valor_literal;
        this.orden_secuencia = orden_secuencia;
        this.historial_calculos_id_calculo = historial_calculos_id_calculo;
        this.operaciones_id_operacion = operaciones_id_operacion;
        this.simbolos_variables_id_simbolo = simbolos_variables_id_simbolo;
    }

    public int getId_detalle() {
        return id_detalle;
    }

    public void setId_detalle(int id_detalle) {
        this.id_detalle = id_detalle;
    }

    public Double getValor_literal() {
        return valor_literal;
    }

    public void setValor_literal(Double valor_literal) {
        this.valor_literal = valor_literal;
    }

    public int getOrden_secuencia() {
        return orden_secuencia;
    }

    public void setOrden_secuencia(int orden_secuencia) {
        this.orden_secuencia = orden_secuencia;
    }

    public int getHistorial_calculos_id_calculo() {
        return historial_calculos_id_calculo;
    }

    public void setHistorial_calculos_id_calculo(int historial_calculos_id_calculo) {
        this.historial_calculos_id_calculo = historial_calculos_id_calculo;
    }

    public Integer getOperaciones_id_operacion() {
        return operaciones_id_operacion;
    }

    public void setOperaciones_id_operacion(Integer operaciones_id_operacion) {
        this.operaciones_id_operacion = operaciones_id_operacion;
    }

    public Integer getSimbolos_variables_id_simbolo() {
        return simbolos_variables_id_simbolo;
    }

    public void setSimbolos_variables_id_simbolo(Integer simbolos_variables_id_simbolo) {
        this.simbolos_variables_id_simbolo = simbolos_variables_id_simbolo;
    }

    @Override
    public String toString() {
        return "Detalle_calculo{" + "id_detalle=" + id_detalle + ", valor_literal=" + valor_literal + ", orden_secuencia=" + orden_secuencia + ", historial_calculos_id_calculo=" + historial_calculos_id_calculo + ", operaciones_id_operacion=" + operaciones_id_operacion + ", simbolos_variables_id_simbolo=" + simbolos_variables_id_simbolo + '}';
    }
}
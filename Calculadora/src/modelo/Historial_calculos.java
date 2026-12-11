package modelo;

import java.sql.Timestamp;

public class Historial_calculos {
    private int id_calculo;
    private String expresion_completa;
    private Double resultado_numerico;
    private String resultado_formateado;
    private String estado;
    private Timestamp fecha_operacion;
    private int id_usuario;

    public Historial_calculos() {
    }

    public Historial_calculos(int id_calculo, String expresion_completa, Double resultado_numerico, String resultado_formateado, String estado, Timestamp fecha_operacion, int id_usuario) {
        this.id_calculo = id_calculo;
        this.expresion_completa = expresion_completa;
        this.resultado_numerico = resultado_numerico;
        this.resultado_formateado = resultado_formateado;
        this.estado = estado;
        this.fecha_operacion = fecha_operacion;
        this.id_usuario = id_usuario;
    }

    public int getId_calculo() {
        return id_calculo;
    }

    public void setId_calculo(int id_calculo) {
        this.id_calculo = id_calculo;
    }

    public String getExpresion_completa() {
        return expresion_completa;
    }

    public void setExpresion_completa(String expresion_completa) {
        this.expresion_completa = expresion_completa;
    }

    public Double getResultado_numerico() {
        return resultado_numerico;
    }

    public void setResultado_numerico(Double resultado_numerico) {
        this.resultado_numerico = resultado_numerico;
    }

    public String getResultado_formateado() {
        return resultado_formateado;
    }

    public void setResultado_formateado(String resultado_formateado) {
        this.resultado_formateado = resultado_formateado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Timestamp getFecha_operacion() {
        return fecha_operacion;
    }

    public void setFecha_operacion(Timestamp fecha_operacion) {
        this.fecha_operacion = fecha_operacion;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    @Override
    public String toString() {
        return "Historial_calculos{" + "id_calculo=" + id_calculo + ", expresion_completa=" + expresion_completa + ", resultado_numerico=" + resultado_numerico + ", resultado_formateado=" + resultado_formateado + ", estado=" + estado + ", fecha_operacion=" + fecha_operacion + ", id_usuario=" + id_usuario + '}';
    }
}
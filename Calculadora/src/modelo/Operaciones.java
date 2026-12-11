package modelo;

public class Operaciones {
    private int id_operacion;
    private String nombre;
    private String simbolo;
    private String categoria;
    private int cantidad_operandos;

    public Operaciones() {
    }

    public Operaciones(int id_operacion, String nombre, String simbolo, String categoria, int cantidad_operandos) {
        this.id_operacion = id_operacion;
        this.nombre = nombre;
        this.simbolo = simbolo;
        this.categoria = categoria;
        this.cantidad_operandos = cantidad_operandos;
    }

    public int getId_operacion() {
        return id_operacion;
    }

    public void setId_operacion(int id_operacion) {
        this.id_operacion = id_operacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getCantidad_operandos() {
        return cantidad_operandos;
    }

    public void setCantidad_operandos(int cantidad_operandos) {
        this.cantidad_operandos = cantidad_operandos;
    }

    @Override
    public String toString() {
        return "Operaciones{" + "id_operacion=" + id_operacion + ", nombre=" + nombre + ", simbolo=" + simbolo + ", categoria=" + categoria + ", cantidad_operandos=" + cantidad_operandos + '}';
    }
}
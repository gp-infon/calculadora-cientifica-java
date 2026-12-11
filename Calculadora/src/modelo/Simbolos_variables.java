package modelo;

public class Simbolos_variables {
    private int id_simbolo;
    private String identificador;
    private String tipo;
    private double valor_numerico;

    public Simbolos_variables() {
    }

    public Simbolos_variables(int id_simbolo, String identificador, String tipo, double valor_numerico) {
        this.id_simbolo = id_simbolo;
        this.identificador = identificador;
        this.tipo = tipo;
        this.valor_numerico = valor_numerico;
    }

    public int getId_simbolo() {
        return id_simbolo;
    }

    public void setId_simbolo(int id_simbolo) {
        this.id_simbolo = id_simbolo;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getValor_numerico() {
        return valor_numerico;
    }

    public void setValor_numerico(double valor_numerico) {
        this.valor_numerico = valor_numerico;
    }

    @Override
    public String toString() {
        return "Simbolos_variables{" + "id_simbolo=" + id_simbolo + ", identificador=" + identificador + ", tipo=" + tipo + ", valor_numerico=" + valor_numerico + '}';
    }
}
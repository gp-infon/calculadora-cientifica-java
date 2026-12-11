package modelo;

import java.sql.Timestamp;

public class Usuarios {
    private int id_usuario;
    private String nombre_usuario;
    private String contrasena_hash;
    private Timestamp fecha_registro;

    public Usuarios() {
    }

    public Usuarios(int id_usuario, String nombre_usuario, String contrasena_hash, Timestamp fecha_registro) {
        this.id_usuario = id_usuario;
        this.nombre_usuario = nombre_usuario;
        this.contrasena_hash = contrasena_hash;
        this.fecha_registro = fecha_registro;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getNombre_usuario() {
        return nombre_usuario;
    }

    public void setNombre_usuario(String nombre_usuario) {
        this.nombre_usuario = nombre_usuario;
    }

    public String getContrasena_hash() {
        return contrasena_hash;
    }

    public void setContrasena_hash(String contrasena_hash) {
        this.contrasena_hash = contrasena_hash;
    }

    public Timestamp getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(Timestamp fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    @Override
    public String toString() {
        return "Usuarios{" + "id_usuario=" + id_usuario + ", nombre_usuario=" + nombre_usuario + ", contrasena_hash=" + contrasena_hash + ", fecha_registro=" + fecha_registro + '}';
    }
}
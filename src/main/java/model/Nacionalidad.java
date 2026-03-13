package model;

public class Nacionalidad {
    private String iso;
    private String nombre;
    private String descripcion;

    public Nacionalidad(String iso, String nombre, String descripcion) {
        this.iso = iso;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
    public String getIso() {
        return iso;
    }
    public void setIso(String iso) {
        this.iso = iso;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}

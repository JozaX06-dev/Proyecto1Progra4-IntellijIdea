package model;

public class Caracteristica {
    private int id;
    private String nombre;
    private Caracteristica padre;
    public Caracteristica(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.padre = null;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Caracteristica getPadre() {
        return padre;
    }
    public void setPadre(Caracteristica padre) {
        this.padre = padre;
    }
}

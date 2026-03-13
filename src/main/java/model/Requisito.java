package model;

public class Requisito {
    private int id;
    private Puesto puesto;
    private Caracteristica caracteristica;
    private int nivelDeseado;
    public Requisito(int id, Puesto puesto, Caracteristica caracteristica, int nivelDeseado) {
        this.id = id;
        this.puesto = puesto;
        this.caracteristica = caracteristica;
        this.nivelDeseado = nivelDeseado;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Puesto getPuesto() {
        return puesto;
    }
    public void setPuesto(Puesto puesto) {
        this.puesto = puesto;
    }
    public Caracteristica getCaracteristica() {
        return caracteristica;
    }
    public void setCaracteristica(Caracteristica caracteristica) {
        this.caracteristica = caracteristica;
    }
    public int getNivelDeseado() {
        return nivelDeseado;
    }
    public void setNivelDeseado(int nivelDeseado) {
        this.nivelDeseado = nivelDeseado;
    }
}

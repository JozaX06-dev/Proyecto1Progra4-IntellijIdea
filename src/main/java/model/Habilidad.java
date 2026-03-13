package model;

public class Habilidad {
    private int id;
    private Oferente oferente;
    private Caracteristica caracteristica;
    private int nivel;
    public Habilidad(int id, Oferente oferente, Caracteristica caracteristica, int nivel) {
        this.id = id;
        this.oferente = oferente;
        this.caracteristica = caracteristica;
        this.nivel = nivel;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Oferente getOferente() {
        return oferente;
    }
    public void setOferente(Oferente oferente) {
        this.oferente = oferente;
    }
    public Caracteristica getCaracteristica() {
        return caracteristica;
    }
    public void setCaracteristica(Caracteristica caracteristica) {
        this.caracteristica = caracteristica;
    }
    public int getNivel() {
        return nivel;
    }
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
}

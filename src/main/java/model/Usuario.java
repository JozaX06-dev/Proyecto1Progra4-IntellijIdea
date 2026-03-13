package model;

public class Usuario {
    private int id;
    private String correo;
    private String clave;
    private boolean activo;
    public Usuario() {
    }
    public Usuario(int id, String correo, String clave, boolean activo) {
        this.id = id;
        this.correo = correo;
        this.clave = clave;
        this.activo = activo;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public String getClave() {
        return clave;
    }
    public void setClave(String clave) {
        this.clave = clave;
    }
    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}

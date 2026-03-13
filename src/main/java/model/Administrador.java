package model;

public class Administrador extends Usuario{
    private String identificacion;
    public Administrador(int id, String correo, String clave, boolean activo, String identificacion) {
        super(id, correo, clave, activo);
        this.identificacion = identificacion;
    }
    public String getIdentificacion() {
        return identificacion;
    }
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }
}

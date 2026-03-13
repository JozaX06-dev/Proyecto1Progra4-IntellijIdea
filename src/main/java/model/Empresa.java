package model;

public class Empresa extends Usuario {
    private String nombre;
    private String localizacion;
    private String telefono;
    private String descripcion;
    public Empresa(int id, String correo, String clave, boolean activo, String nombre, String localizacion, String telefono, String descripcion) {
        super(id, correo, clave, activo);
        this.nombre = nombre;
        this.localizacion = localizacion;
        this.telefono = telefono;
        this.descripcion = descripcion;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getLocalizacion() {
        return localizacion;
    }
    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}

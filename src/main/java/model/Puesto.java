package model;

public class Puesto {
    private int id;
    private String descripcion;
    private double salario;
    private boolean publico;
    private boolean activo;
    private Empresa empresa;
    public Puesto(int id, String descripcion, double salario, boolean publico, boolean activo, Empresa empresa) {
        this.id = id;
        this.descripcion = descripcion;
        this.salario = salario;
        this.publico = publico;
        this.activo = activo;
        this.empresa = empresa;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }
    public boolean isPublico() {
        return publico;
    }
    public void setPublico(boolean publico) {
        this.publico = publico;
    }
    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    public Empresa getEmpresa() {
        return empresa;
    }
    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }
}

package com.contabilidad.model;

public class Contribuyente {
    private int id;
    private String nombre;
    private String rfc;
    private String curp;
    private String regimen;
    private String actividad;
    private String email;
    private String telefono;

    public Contribuyente() {}

    public Contribuyente(int id, String nombre, String rfc, String curp, String regimen, String actividad, String email, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.rfc = rfc;
        this.curp = curp;
        this.regimen = regimen;
        this.actividad = actividad;
        this.email = email;
        this.telefono = telefono;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getRfc() { return rfc; }
    public void setRfc(String rfc) { this.rfc = rfc; }
    public String getCurp() { return curp; }
    public void setCurp(String curp) { this.curp = curp; }
    public String getRegimen() { return regimen; }
    public void setRegimen(String regimen) { this.regimen = regimen; }
    public String getActividad() { return actividad; }
    public void setActividad(String actividad) { this.actividad = actividad; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}

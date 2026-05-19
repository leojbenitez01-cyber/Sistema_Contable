package com.contabilidad.model;

public class ControlMensual {
    private int id;
    private int contribuyenteId;
    private int anio;
    private int mes;
    private String isr;
    private String iva;
    private String diot;
    private String anual;
    private String pagosProvisionales;

    public ControlMensual() {}

    public ControlMensual(int id, int contribuyenteId, int anio, int mes, String isr, String iva, String diot, String anual, String pagosProvisionales) {
        this.id = id;
        this.contribuyenteId = contribuyenteId;
        this.anio = anio;
        this.mes = mes;
        this.isr = isr;
        this.iva = iva;
        this.diot = diot;
        this.anual = anual;
        this.pagosProvisionales = pagosProvisionales;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getContribuyenteId() { return contribuyenteId; }
    public void setContribuyenteId(int contribuyenteId) { this.contribuyenteId = contribuyenteId; }
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }
    public int getMes() { return mes; }
    public void setMes(int mes) { this.mes = mes; }
    public String getIsr() { return isr; }
    public void setIsr(String isr) { this.isr = isr; }
    public String getIva() { return iva; }
    public void setIva(String iva) { this.iva = iva; }
    public String getDiot() { return diot; }
    public void setDiot(String diot) { this.diot = diot; }
    public String getAnual() { return anual; }
    public void setAnual(String anual) { this.anual = anual; }
    public String getPagosProvisionales() { return pagosProvisionales; }
    public void setPagosProvisionales(String pagosProvisionales) { this.pagosProvisionales = pagosProvisionales; }
}

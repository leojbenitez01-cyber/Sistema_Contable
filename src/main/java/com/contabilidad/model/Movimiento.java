package com.contabilidad.model;

import java.sql.Date;

public class Movimiento {
    private int id;
    private int contribuyenteId;
    private Date fecha;
    private String tipo;
    private String concepto;
    private double monto;
    private String metodoPago;
    private String categoria;

    public Movimiento() {}

    public Movimiento(int id, int contribuyenteId, Date fecha, String tipo, String concepto, double monto, String metodoPago, String categoria) {
        this.id = id;
        this.contribuyenteId = contribuyenteId;
        this.fecha = fecha;
        this.tipo = tipo;
        this.concepto = concepto;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.categoria = categoria;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getContribuyenteId() { return contribuyenteId; }
    public void setContribuyenteId(int contribuyenteId) { this.contribuyenteId = contribuyenteId; }
    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getConcepto() { return concepto; }
    public void setConcepto(String concepto) { this.concepto = concepto; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}

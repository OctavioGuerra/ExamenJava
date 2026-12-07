package com.example.estetica_canina_colita_feliz.model;

public abstract class AtencionMascota {
    private int precio;
    private int fechaDeAtencion;
    private String nombreDeMascota;
    private double pesoKg;
    private String tipoDePelaje;
    private  Tutor tutor;

    public AtencionMascota(int fechaDeAtencion, String nombreDeMascota, double pesoKg, int precio, String tipoDePelaje, Tutor tutor) {
        this.fechaDeAtencion = fechaDeAtencion;
        this.nombreDeMascota = nombreDeMascota;
        this.pesoKg = pesoKg;
        this.precio = precio;
        this.tipoDePelaje = tipoDePelaje;
        this.tutor = tutor;
    }

    public int getFechaDeAtencion() {
        return fechaDeAtencion;
    }

    public void setFechaDeAtencion(int fechaDeAtencion) {
        this.fechaDeAtencion = fechaDeAtencion;
    }

    public String getNombreDeMascota() {
        return nombreDeMascota;
    }

    public void setNombreDeMascota(String nombreDeMascota) {
        this.nombreDeMascota = nombreDeMascota;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getTipoDePelaje() {
        return tipoDePelaje;
    }

    public void setTipoDePelaje(String tipoDePelaje) {
        this.tipoDePelaje = tipoDePelaje;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public void setTutor(Tutor tutor) {
        this.tutor = tutor;
    }

    public abstract int CalculoDeAtencion();

}

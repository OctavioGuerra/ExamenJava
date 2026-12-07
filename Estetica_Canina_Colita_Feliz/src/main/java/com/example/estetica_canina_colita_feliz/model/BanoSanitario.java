package com.example.estetica_canina_colita_feliz.model;

public class BanoSanitario extends AtencionMascota{
    private String tipoDeShampu;
    private double requiereLimpiezaDeOidos;

    public BanoSanitario(int fechaDeAtencion, String nombreDeMascota, double pesoKg, int precio, String tipoDePelaje, Tutor tutor, double requiereLimpiezaDeOidos, String tipoDeShampu) {
        super(fechaDeAtencion, nombreDeMascota, pesoKg, precio, tipoDePelaje, tutor);
        this.requiereLimpiezaDeOidos = requiereLimpiezaDeOidos;
        this.tipoDeShampu = tipoDeShampu;
    }

    public double getRequiereLimpiezaDeOidos() {
        return requiereLimpiezaDeOidos;
    }

    public void setRequiereLimpiezaDeOidos(double requiereLimpiezaDeOidos) {
        this.requiereLimpiezaDeOidos = requiereLimpiezaDeOidos;
    }

    public String getTipoDeShampu() {
        return tipoDeShampu;
    }

    public void setTipoDeShampu(String tipoDeShampu) {
        this.tipoDeShampu = tipoDeShampu;
    }

    @Override
    public int CalculoDeAtencion() {
        return 0;
    }


}

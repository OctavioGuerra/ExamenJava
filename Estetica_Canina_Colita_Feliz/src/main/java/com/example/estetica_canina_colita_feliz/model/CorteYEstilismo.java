package com.example.estetica_canina_colita_feliz.model;

public class CorteYEstilismo extends AtencionMascota{
    private String estiloCorte;
    private boolean requiereCortarUnas;

    public CorteYEstilismo(String fechaDeAtencion, String nombreDeMascota, double pesoKg, int precio, String tipoDePelaje, Tutor tutor, String estiloCorte, boolean requiereCortarUnas) {
        super(fechaDeAtencion, nombreDeMascota, pesoKg, precio, tipoDePelaje, tutor);
        this.estiloCorte = estiloCorte;
        this.requiereCortarUnas = requiereCortarUnas;
    }

    public String getEstiloCorte() {
        return estiloCorte;
    }

    public void setEstiloCorte(String estiloCorte) {
        if(estiloCorte.isEmpty()){
            throw new IllegalArgumentException("Error, el estilo de corte no puede estar vacio!.");
        }
        this.estiloCorte = estiloCorte;
    }

    public boolean isRequiereCortarUnas() {
        return requiereCortarUnas;
    }

    public void setRequiereCortarUnas(boolean requiereCortarUnas) {
        this.requiereCortarUnas = requiereCortarUnas;
    }

    @Override
    public int CalculoDeAtencion() {
        return 0;
    }

}

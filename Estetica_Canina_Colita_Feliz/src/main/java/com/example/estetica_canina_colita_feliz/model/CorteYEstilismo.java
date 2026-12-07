package com.example.estetica_canina_colita_feliz.model;

public class CorteYEstilismo extends AtencionMascota{
    private String estiloCorte;
    private boolean requiereCortarUñas;

    public CorteYEstilismo(int fechaDeAtencion, String nombreDeMascota, double pesoKg, int precio, String tipoDePelaje, Tutor tutor, String estiloCorte, boolean requiereCortarUñas) {
        super(fechaDeAtencion, nombreDeMascota, pesoKg, precio, tipoDePelaje, tutor);
        this.estiloCorte = estiloCorte;
        this.requiereCortarUñas = requiereCortarUñas;
    }

    public String getEstiloCorte() {
        return estiloCorte;
    }

    public void setEstiloCorte(String estiloCorte) {
        this.estiloCorte = estiloCorte;
    }

    public boolean isRequiereCortarUñas() {
        return requiereCortarUñas;
    }

    public void setRequiereCortarUñas(boolean requiereCortarUñas) {
        this.requiereCortarUñas = requiereCortarUñas;
    }

    @Override
    public int CalculoDeAtencion() {
        return 0;
    }

}

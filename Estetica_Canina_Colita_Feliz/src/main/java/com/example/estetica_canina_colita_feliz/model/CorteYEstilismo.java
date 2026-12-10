package com.example.estetica_canina_colita_feliz.model;

import java.util.List;

public class CorteYEstilismo extends AtencionMascota{
    public static final List<String> EstilosValidos = List.of("Raza", "Verano");
    private String estiloCorte;
    private boolean requiereCortarUnas;

    public CorteYEstilismo(String codigo, String estado, String fechaDeAtencion, String nombreDeMascota, double pesoKg, int precio, String tipoDePelaje, Tutor tutor, String estiloCorte, boolean requiereCortarUnas) {
        super(codigo, estado, fechaDeAtencion, nombreDeMascota, pesoKg, precio, tipoDePelaje, tutor);
        this.estiloCorte = estiloCorte;
        this.requiereCortarUnas = requiereCortarUnas;
    }

    public String getEstiloCorte() {
        return estiloCorte;
    }

    public void setEstiloCorte(String estiloCorte) {
        if(estiloCorte == null || !EstilosValidos.contains(estiloCorte)){
            throw new IllegalArgumentException("Error, el estilo de corte no puede estar vacio!, Estilos validos: "+EstilosValidos);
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
        int totalDeAtencion = getPrecio();
        if(requiereCortarUnas){
            totalDeAtencion +=2500;
        }
        return totalDeAtencion;
    }

    @Override
    public int calcularDuracionMinutos() {
        int minutosAtencion = 40;
        if(requiereCortarUnas){
            minutosAtencion += 20;
        }
        if("Raza".equalsIgnoreCase(estiloCorte)){
            minutosAtencion += 15;
        }
        return minutosAtencion;
    }

    @Override
    public String getNombreTipoServicio() {
        return "Corte y Estilismo";
    }
}

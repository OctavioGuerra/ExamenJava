package com.example.estetica_canina_colita_feliz.model;

import java.util.List;

public class BanoSanitario extends AtencionMascota{
    public static final List<String> ChampusValidos = List.of("Hipoalergenico", "Antipulgas");
    private String tipoDeShampoo;
    private boolean requiereLimpiezaDeOidos;

    public BanoSanitario(String codigo, String estado, String fechaDeAtencion, String nombreDeMascota, double pesoKg, int precio, String tipoDePelaje, Tutor tutor, boolean requiereLimpiezaDeOidos, String tipoDeShampoo) {
        super(codigo, estado, fechaDeAtencion, nombreDeMascota, pesoKg, precio, tipoDePelaje, tutor);
        this.requiereLimpiezaDeOidos = requiereLimpiezaDeOidos;
        this.tipoDeShampoo = tipoDeShampoo;
    }

    public boolean getRequiereLimpiezaDeOidos() {
        return requiereLimpiezaDeOidos;
    }

    public void setRequiereLimpiezaDeOidos(boolean requiereLimpiezaDeOidos) {
        this.requiereLimpiezaDeOidos = requiereLimpiezaDeOidos;
    }

    public String getTipoDeShampoo() {
        return tipoDeShampoo;
    }

    public void setTipoDeShampoo(String tipoDeShampoo) {
        if(tipoDeShampoo == null || !ChampusValidos.contains(tipoDeShampoo)){
            throw new IllegalArgumentException("Error, el Shampoo no puede estar vacio!, opciones validas"+ChampusValidos);
        }
        this.tipoDeShampoo = tipoDeShampoo;
    }

    @Override
    public int CalculoDeAtencion() {
        int totalDeAtencion = getPrecio();
        if("Antipulgas".equalsIgnoreCase(tipoDeShampoo)){
            totalDeAtencion +=3000;
        }
        return totalDeAtencion;
    }

    @Override
    public int calcularDuracionMinutos() {
        int minutosAtencion = 60;
        if(requiereLimpiezaDeOidos){
            minutosAtencion += 10;
        }
        if("Largo".equalsIgnoreCase(getTipoDePelaje())){
            minutosAtencion += 15;
        }
        return minutosAtencion;
    }

    @Override
    public String getNombreTipoServicio() {
        return "Baño Sanitario";
    }
}

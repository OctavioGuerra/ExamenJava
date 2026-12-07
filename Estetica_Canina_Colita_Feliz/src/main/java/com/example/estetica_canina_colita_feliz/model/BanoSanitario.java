package com.example.estetica_canina_colita_feliz.model;

public class BanoSanitario extends AtencionMascota{
    private String tipoDeShampoo;
    private boolean requiereLimpiezaDeOidos;

    public BanoSanitario(String fechaDeAtencion, String nombreDeMascota, double pesoKg, int precio, String tipoDePelaje, Tutor tutor, boolean requiereLimpiezaDeOidos, String tipoDeShampu) {
        super(fechaDeAtencion, nombreDeMascota, pesoKg, precio, tipoDePelaje, tutor);
        this.requiereLimpiezaDeOidos = requiereLimpiezaDeOidos;
        this.tipoDeShampoo = tipoDeShampu;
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
        if(tipoDeShampoo.isEmpty()){
            throw new IllegalArgumentException("Error, el Shampoo no puede estar vacio!.");
        }
        this.tipoDeShampoo = tipoDeShampoo;
    }

    @Override
    public int CalculoDeAtencion() {
        return 0;
    }


}

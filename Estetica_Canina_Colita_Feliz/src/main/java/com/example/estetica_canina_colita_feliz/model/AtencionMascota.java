package com.example.estetica_canina_colita_feliz.model;

public abstract class AtencionMascota implements Agendable {
    private int precio;
    private String fechaDeAtencion;
    private String nombreDeMascota;
    private double pesoKg;
    private String tipoDePelaje;
    private  Tutor tutor;

    public AtencionMascota(String fechaDeAtencion, String nombreDeMascota, double pesoKg, int precio, String tipoDePelaje, Tutor tutor) {
        this.fechaDeAtencion = fechaDeAtencion;
        this.nombreDeMascota = nombreDeMascota;
        this.pesoKg = pesoKg;
        this.precio = precio;
        this.tipoDePelaje = tipoDePelaje;
        this.tutor = tutor;
    }

    public String getFechaDeAtencion() {
        return fechaDeAtencion;
    }

    public void setFechaDeAtencion(String fechaDeAtencion) {
        if(fechaDeAtencion.isEmpty()){
            throw new IllegalArgumentException("Error, no es posible dejar la fecha de atencion vacia!.");
        }

        this.fechaDeAtencion = fechaDeAtencion;
    }

    public String getNombreDeMascota() {
        return nombreDeMascota;
    }

    public void setNombreDeMascota(String nombreDeMascota) {
        if(nombreDeMascota.isEmpty()){
            throw new IllegalArgumentException("Error, el nombre de la mascota no puede estar vacio!.");
        }
        this.nombreDeMascota = nombreDeMascota;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        if(pesoKg<=0){
            throw new IllegalArgumentException("Error, el peso de la mascota no puede ser 0 o menor!.");
        }
        this.pesoKg = pesoKg;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        if(precio<0){
            throw new IllegalArgumentException("Error, el precio no puede ser menor a 0!.");
        }
        this.precio = precio;
    }

    public String getTipoDePelaje() {
        return tipoDePelaje;
    }

    public void setTipoDePelaje(String tipoDePelaje) {
        if(tipoDePelaje.isEmpty()){
            throw new IllegalArgumentException("Error, el tipo de pelaje de la mascota no puede estar vacio!.");
        }
        this.tipoDePelaje = tipoDePelaje;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public void setTutor(Tutor tutor) {
        if(tutor == null){
            throw new IllegalArgumentException("La atención debe estar asociada obligatoriamente a un tutor!.");
        }
        this.tutor = tutor;
    }

    public abstract int CalculoDeAtencion();

}

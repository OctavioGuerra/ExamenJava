package com.example.estetica_canina_colita_feliz.model;

import java.util.List;

public abstract class AtencionMascota implements Agendable {
    public static final List<String> EstadosValidos = List.of("En espera", "En proceso", "Listo", "Entregado");
    public static final List<String> PelajesValidos = List.of("Corto", "Medio", "Largo");
    private String codigo;
    private int precio;
    private String fechaDeAtencion;
    private String nombreDeMascota;
    private double pesoKg;
    private String tipoDePelaje;
    private  Tutor tutor;
    private String estado;

    public AtencionMascota(String codigo, String estado, String fechaDeAtencion, String nombreDeMascota, double pesoKg, int precio, String tipoDePelaje, Tutor tutor) {
        setCodigo(codigo);
        setEstado(estado);
        this.fechaDeAtencion = fechaDeAtencion;
        this.nombreDeMascota = nombreDeMascota;
        this.pesoKg = pesoKg;
        this.precio = precio;
        this.tipoDePelaje = tipoDePelaje;
        this.tutor = tutor;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if(codigo == null || codigo.isEmpty() || !codigo.matches("^PEL-\\d{4}$")){
            throw new IllegalArgumentException("Error, el codigo de atencion no puede estar vacio! y debe tener el formato PEL-XXXX.");
        }
        this.codigo = codigo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if(estado == null || !EstadosValidos.contains(estado)){
            throw new IllegalArgumentException("Error, estado invalido, valores permitidos:" +EstadosValidos);
        }
        this.estado = estado;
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
        if(tipoDePelaje == null || !PelajesValidos.contains(tipoDePelaje)){
            throw new IllegalArgumentException("Error, el pelaje no puede estar vacio. Pelajes validos:" +PelajesValidos);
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

    public int CalculoDeAtencion(double pesoKg) {
        int total = CalculoDeAtencion();
        if(pesoKg > 20.0){
            total += 2000;
        }
        return total;
    }


    public abstract String getNombreTipoServicio();
}

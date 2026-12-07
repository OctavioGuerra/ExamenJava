package com.example.estetica_canina_colita_feliz.model;

public class Tutor {
    private int rut;
    private String nombreTutor;
    private int telefono;

    public Tutor(String nombreTutor, int rut, int telefono) {
        this.nombreTutor = nombreTutor;
        this.rut = rut;
        this.telefono = telefono;
    }

    public String getNombreTutor() {
        return nombreTutor;
    }

    public void setNombreTutor(String nombreTutor) {
        this.nombreTutor = nombreTutor;
    }

    public int getRut() {
        return rut;
    }

    public void setRut(int rut) {
        this.rut = rut;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }
}

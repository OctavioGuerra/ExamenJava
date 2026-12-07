package com.example.estetica_canina_colita_feliz.model;

public class Tutor {
    private String rut;
    private String nombreTutor;
    private int telefono;

    public Tutor(String nombreTutor, String rut, int telefono) {
        this.nombreTutor = nombreTutor;
        this.rut = rut;
        this.telefono = telefono;
    }

    public String getNombreTutor() {
        return nombreTutor;
    }

    public void setNombreTutor(String nombreTutor) {
        if(nombreTutor.isEmpty()){
            throw new IllegalArgumentException("Error, el nombre del tutor no puede estar vacio!.");
        }
        this.nombreTutor = nombreTutor;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if(rut == null || rut.trim().isEmpty()){
            throw new IllegalArgumentException("Error, el rut no puede estar vacio!.");
        }
        if(!rut.contains("-")){
            throw new IllegalArgumentException("El RUT debe incluir el guion y el dígito verificador (ej: 12345678-9).");
        }
        this.rut = rut;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        if(telefono<9 || telefono>9){
            throw new IllegalArgumentException("Error, el numero de telefono no puede ser mayor a 9 ni menor a 9!.");
        }
        this.telefono = telefono;
    }
}

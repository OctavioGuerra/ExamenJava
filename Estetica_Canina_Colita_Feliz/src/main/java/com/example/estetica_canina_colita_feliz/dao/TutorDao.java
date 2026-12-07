package com.example.estetica_canina_colita_feliz.dao;

import com.example.estetica_canina_colita_feliz.model.AtencionMascota;
import com.example.estetica_canina_colita_feliz.model.Tutor;

import java.sql.SQLException;

public interface TutorDao {

    AtencionMascota buscarPorCodigo(String codigo) throws SQLException;
    Tutor buscarPorRut(String rut) throws SQLException;
    int contarMascotaPorTutor(String rut) throws SQLException;
    void agregarTutor(Tutor tutor) throws SQLException;
}

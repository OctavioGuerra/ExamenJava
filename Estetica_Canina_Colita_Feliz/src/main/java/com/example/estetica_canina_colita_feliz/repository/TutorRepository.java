package com.example.estetica_canina_colita_feliz.repository;


import com.example.estetica_canina_colita_feliz.dao.TutorDao;
import com.example.estetica_canina_colita_feliz.dao.TutorDaoMySql;
import com.example.estetica_canina_colita_feliz.model.Tutor;

import java.sql.SQLException;

public class TutorRepository {

    private final TutorDao dao;
    public TutorRepository(TutorDao dao){
        this.dao = dao;
    }


    public Tutor buscarTutorPorRut(String rut) throws SQLException {
        try{
            return dao.buscarTutorPorRut(rut);
        }
        catch (Exception e) {
            throw new RuntimeException("Error al listar el tutor, Razon: "+e.getMessage());
        }
    }


    public int contarMascotaPorTutor(String rut) throws SQLException {
        try{
            return dao.contarMascotaPorTutor(rut);
        }
        catch (Exception e) {
            throw new RuntimeException("Error al contar las mascotas por tutor, Razon: "+e.getMessage());
        }


    }


    public void agregarTutor(Tutor tutor) throws SQLException {
        try{
            if (dao.buscarTutorPorRut(tutor.getRut()) != null) {
                throw new RuntimeException("El tutor con RUT " + tutor.getRut() + " ya está registrado.");
            }
            dao.agregarTutor(tutor);

        }
        catch (Exception e) {
            throw new RuntimeException("Error al agregar el tutor, Razon: "+e.getMessage());
        }

    }
}

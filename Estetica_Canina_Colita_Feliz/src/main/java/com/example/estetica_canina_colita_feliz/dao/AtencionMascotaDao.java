package com.example.estetica_canina_colita_feliz.dao;

import com.example.estetica_canina_colita_feliz.model.AtencionMascota;

import java.sql.SQLException;
import java.util.List;

public interface AtencionMascotaDao {

    List<AtencionMascota> listar() throws SQLException;
    void agregar(AtencionMascota nuevo)throws SQLException;
    void actualizar(AtencionMascota mascota) throws SQLException;
    void eliminar(String codigo) throws SQLException;
    AtencionMascota buscarPorCodigo(String codigo) throws SQLException;
}

package com.example.estetica_canina_colita_feliz.repository;

import com.example.estetica_canina_colita_feliz.dao.AtencionMascotaDao;
import com.example.estetica_canina_colita_feliz.dao.AtencionMascotaDaoMySql;
import com.example.estetica_canina_colita_feliz.model.AtencionMascota;
import com.example.estetica_canina_colita_feliz.model.BanoSanitario;
import com.example.estetica_canina_colita_feliz.model.CorteYEstilismo;

import java.sql.SQLException;
import java.util.List;

public class AtencionMascotaRepository {
        private final AtencionMascotaDao dao;

        public AtencionMascotaRepository(AtencionMascotaDao dao) {
            this.dao = dao;
        }

    public List<AtencionMascota> listar() throws SQLException {
        try{
            return dao.listar();
        }
        catch (Exception e) {
            throw new RuntimeException("Error al listar la atencion a la mascota, Razon: "+e.getMessage());
        }
    }

    public void actualizar(AtencionMascota mascota) throws SQLException {
        try {
            AtencionMascota actual = dao.buscarPorCodigo(mascota.getCodigo());
            if (actual != null) {
                if ("Entregado".equalsIgnoreCase(actual.getEstado())) {
                    throw new IllegalArgumentException("No se puede editar una atencion en estado Entregado.");
                }
                int EActual = AtencionMascota.EstadosValidos.indexOf(actual.getEstado());
                int ENuevo = AtencionMascota.EstadosValidos.indexOf(mascota.getEstado());
                if (ENuevo != EActual && ENuevo != EActual + 1) {
                    throw new IllegalArgumentException("El estado solo puede avanzar al siguiente en el orden definido.");
                }
            }
            dao.actualizar(mascota);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar la atencion de mascota. Razon: " + e.getMessage());
        }
    }

    public void agregar(AtencionMascota nuevo) throws SQLException {
        try {
            String estadoInicial = AtencionMascota.EstadosValidos.get(0);
            if (!estadoInicial.equals(nuevo.getEstado())) {
                throw new IllegalArgumentException("Toda atencion nueva debe registrarse en estado: " + estadoInicial);
            }
            List<AtencionMascota> lista = dao.listar();
            int mascotasTutor = 0;
            int banosActivos = 0;
            int cortesActivos = 0;
            for(AtencionMascota A : lista){
                if(A.getTutor() != null && A.getTutor().getRut().equalsIgnoreCase(nuevo.getTutor().getRut())){
                    mascotasTutor++;
                }
                if(!"Entregado".equalsIgnoreCase(A.getEstado())){
                    if(A instanceof BanoSanitario){
                        banosActivos++;
                    }else if (A instanceof CorteYEstilismo){
                        cortesActivos++;
                    }
                }
            }
            if(mascotasTutor >= 4){
                throw new IllegalArgumentException("El tutor ya alcanzo el maximo de 4 mascotas por tutor permitidas");
            }
            if(nuevo instanceof BanoSanitario && banosActivos >= 8){
                throw new IllegalArgumentException("No hay espacio disponible. Maximo de baños activos alcanzado (8)");
            }
            if(nuevo instanceof CorteYEstilismo && cortesActivos >= 5){
                throw new IllegalArgumentException("No hay espacio disponible. Maximo de cortes activos alcanzado (5)");
            }
            dao.agregar(nuevo);
        }catch (IllegalArgumentException e){
            throw e;
        }catch (Exception e){
            throw new RuntimeException("Error al agregar la atencion de mascota. Razon: "+e.getMessage());
        }
    }

    public void eliminar(String codigo) throws SQLException {
        try {
            AtencionMascota actual = dao.buscarPorCodigo(codigo);
            if(actual != null && "Entregado".equalsIgnoreCase(actual.getEstado())){
                throw new IllegalArgumentException("No se puede eliminar una atencion en estado de Entregado.");
            }
            dao.eliminar(codigo);
        }catch (IllegalArgumentException e){
            throw e;
        }catch (Exception e){
            throw new RuntimeException("Error al eliminaer el servicio de la mascota, Razon: "+e.getMessage());
        }
    }

    public AtencionMascota buscarPorCodigo(String codigo) throws SQLException {
        try {
            return dao.buscarPorCodigo(codigo);
        }catch (Exception e){
            throw new RuntimeException("Error al buscar la atencion de mascota, Razon: "+e.getMessage());
        }
    }
}

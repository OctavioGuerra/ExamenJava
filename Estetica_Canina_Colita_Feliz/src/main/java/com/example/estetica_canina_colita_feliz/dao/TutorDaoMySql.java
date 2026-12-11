package com.example.estetica_canina_colita_feliz.dao;

import com.example.estetica_canina_colita_feliz.conexion.Conexion;
import com.example.estetica_canina_colita_feliz.model.Tutor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TutorDaoMySql implements TutorDao {

    @Override
    public Tutor buscarTutorPorRut(String rut) throws SQLException {
        Tutor tutor = null;
        String sql = "SELECT rut, nombre_tutor, telefono FROM tutor WHERE rut = (?)";
        try(Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, rut);

            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){ //se utiliza un if ya que es para un solo registro por rut, si se necesitara retornar toda la consulta seria un while
                    tutor = new Tutor(
                            rs.getString("nombre_tutor"),
                            rs.getString("rut"),
                            rs.getInt("telefono")
                    );
                }

            }


        }
        return tutor;

    }

    @Override
    public int contarMascotaPorTutor(String rut) throws SQLException {//Contador de mascotas por tutor (mediante el rut del tutor)
        int total = 0;
        String sql = "SELECT COUNT(*) FROM ATENCION_MASCOTA WHERE rut_tutor = ?";
        try(Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, rut);

             try(ResultSet rs = ps.executeQuery()){
                 if(rs.next()){
                     total= rs.getInt(1); // Se Obtiene el valor numérico que retornó COUNT(*), siempre utilizar el if si es para un solo registro
                 }
             }
        }
        return total;

    }

    @Override
    public void agregarTutor(Tutor tutor) throws SQLException {
        String sql ="INSERT INTO tutor(rut, nombre_tutor, telefono) VALUES(?,?,?)";
        try(Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, tutor.getRut());
            ps.setString(2, tutor.getNombreTutor());
            ps.setInt(3, tutor.getTelefono());

            ps.executeUpdate();
            if(ps.executeUpdate() == 0) {
                throw new SQLException("No se pudo eliminar el Tutor (Tutor inexistente)");
            }
        }
    }
}

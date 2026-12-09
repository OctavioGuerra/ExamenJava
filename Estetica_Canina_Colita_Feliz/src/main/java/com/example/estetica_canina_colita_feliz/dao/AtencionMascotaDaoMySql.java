package com.example.estetica_canina_colita_feliz.dao;

import com.example.estetica_canina_colita_feliz.conexion.Conexion;
import com.example.estetica_canina_colita_feliz.model.AtencionMascota;
import com.example.estetica_canina_colita_feliz.model.BanoSanitario;
import com.example.estetica_canina_colita_feliz.model.CorteYEstilismo;
import com.example.estetica_canina_colita_feliz.model.Tutor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AtencionMascotaDaoMySql implements AtencionMascotaDao{

    @Override
    public List<AtencionMascota> listar() throws SQLException {
        List<AtencionMascota> lista = new ArrayList<>();
        String sql = "SELECT * FROM atencion_mascota";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()){
                Tutor tutor = new Tutor(
                        rs.getString("rut"),
                        rs.getString("nombre_tutor"),
                        rs.getInt("telefono")
                );

                AtencionMascota atencionMascota;
                String limpieza = rs.getString("tipo_servicio");
                if(limpieza != null && limpieza.equalsIgnoreCase("BANO")){
                    atencionMascota = new BanoSanitario(
                            rs.getString("codigo"),
                            rs.getString("estado"),
                            rs.getString("fecha_atencion"),
                            rs.getString("nombre_mascota"),
                            rs.getDouble("peso_kg"),
                            rs.getInt("precio"),
                            rs.getString("tipo_pelaje"),
                            tutor,
                            rs.getBoolean("requiere_limpieza_oidos"),
                            rs.getString("tipo_Shampu")
                    );
                }else {
                    atencionMascota = new CorteYEstilismo(
                            rs.getString("codigo"),
                            rs.getString("estado"),
                            rs.getString("fecha_atencion"),
                            rs.getString("nombre_mascota"),
                            rs.getDouble("peso_kg"),
                            rs.getInt("precio"),
                            rs.getString("tipo_pelaje"),
                            tutor,
                            rs.getString("tipo_corte"),
                            rs.getBoolean("requiere_cortar_uñas")
                    );
                }
                lista.add(atencionMascota);
            }
        }
        return lista;
    }
    @Override
    public void agregar(AtencionMascota nuevo) throws SQLException {
        String sql = "INSERT INTO atencion_mascota (codigo, estado, fecha_atencion, nombre_mascota, peso_kg, precio, tipo_pelaje, rut_tutor, tipo_servicio, requiere_limpieza_oidos, tipo_champu, estilo_corte, requiere_corte_unas) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        try(Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, nuevo.getCodigo());
            ps.setString(2, nuevo.getEstado());
            ps.setString(3, nuevo.getFechaDeAtencion());
            ps.setString(4, nuevo.getNombreDeMascota());
            ps.setDouble(5, nuevo.getPesoKg());
            ps.setInt(6, nuevo.getPrecio());
            ps.setString(7, nuevo.getTipoDePelaje());
            ps.setString(8, nuevo.getTutor().getRut());
            if(nuevo instanceof BanoSanitario){
                ps.setString(9,"BANO");
                ps.setBoolean(10, ((BanoSanitario)nuevo).getRequiereLimpiezaDeOidos());
                ps.setString(11, ((BanoSanitario)nuevo).getTipoDeShampoo());
                ps.setString(12, null);
                ps.setString(13, null);
            } else {
                ps.setString(9,"CORTE");
                ps.setString(10, null);
                ps.setString(11, null);
                ps.setString(12, ((CorteYEstilismo)nuevo).getEstiloCorte());
                ps.setBoolean(13, ((CorteYEstilismo)nuevo).isRequiereCortarUnas());
            }
            ps.executeUpdate();
            if(ps.executeUpdate() == 0) {
                throw new SQLException("No se pudo agregar la atención en la base de datos).");
            }
        }

    }

    @Override
    public void eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM atencion_mascota WHERE codigo= ?";
        try (Connection con = Conexion.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, codigo);
            ps.executeUpdate();
            if(ps.executeUpdate() == 0) {
                throw new SQLException("No se pudo eliminar la atencion, (codigo inexistente)");
            }
        }
    }

    @Override
    public AtencionMascota buscarPorCodigo(String codigo) throws SQLException {
        try(Connection con = Conexion.getConnection()){
            String sql = "SELECT * FROM atencion_mascota WHERE codigo = ?";
            try(PreparedStatement ps = con.prepareStatement(sql)){
                ps.setString(1, codigo);
                try(ResultSet rs = ps.executeQuery()){
                    if(rs.next()){
                        Tutor tutor = null;
                        String sqlTutor = "SELECT * FROM tutor WHERE rut = ?";
                        try(PreparedStatement psTutor = con.prepareStatement(sqlTutor)){
                            psTutor.setString(1, rs.getString("rut_tutor"));
                            try (ResultSet rsTutor = psTutor.executeQuery()){
                                if(rsTutor.next()){
                                    tutor = new Tutor(
                                            rsTutor.getString("rut"),
                                            rsTutor.getString("nombre_tutor"),
                                            rsTutor.getInt("telefono")
                                    );
                                }
                            }
                        }
                        if ("BANO".equalsIgnoreCase(rs.getString("tipo_servicio"))){
                            return new BanoSanitario(
                                    rs.getString("codigo"),
                                    rs.getString("estado"),
                                    rs.getString("fecha_atencion"),
                                    rs.getString("nombre_mascota"),
                                    rs.getDouble("peso_kg"),
                                    rs.getInt("precio"),
                                    rs.getString("tipo_pelaje"),
                                    tutor,
                                    rs.getBoolean("requiere_limpieza_oidos"),
                                    rs.getString("tipo_Shampu")
                            );
                        }else{
                            return new CorteYEstilismo(
                                    rs.getString("codigo"),
                                    rs.getString("estado"),
                                    rs.getString("fecha_atencion"),
                                    rs.getString("nombre_mascota"),
                                    rs.getDouble("peso_kg"),
                                    rs.getInt("precio"),
                                    rs.getString("tipo_pelaje"),
                                    tutor,
                                    rs.getString("tipo_corte"),
                                    rs.getBoolean("requiere_cortar_uñas")

                            );
                        }
                    }
                    return null;
                }
            }
        }
    }

    @Override
    public void actualizar(AtencionMascota mascota) throws SQLException {
        String sql = "UPDATE atencion_mascota SET estado = ?, fecha_atencion = ?, nombre_mascota = ?, peso_kg = ?, precio = ?, tipo_pelaje = ?, rut_tutor = ?, tipo_servicio = ?, requiere_limpieza_oidos = ?, tipo_champu = ?, estilo_corte = ?, requiere_corte_unas = ? WHERE codigo = ?";
        try(Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, mascota.getEstado());
            ps.setString(2, mascota.getFechaDeAtencion());
            ps.setString(3, mascota.getNombreDeMascota());
            ps.setDouble(4, mascota.getPesoKg());
            ps.setInt(5, mascota.getPrecio());
            ps.setString(6, mascota.getTipoDePelaje());
            ps.setString(7, mascota.getTutor().getRut());
            if(mascota instanceof BanoSanitario){
                ps.setString(8,"BANO");
                ps.setBoolean(9, ((BanoSanitario)mascota).getRequiereLimpiezaDeOidos());
                ps.setString(10, ((BanoSanitario)mascota).getTipoDeShampoo());
                ps.setString(11, null);
                ps.setString(12, null);
            } else {
                ps.setString(8,"CORTE");
                ps.setString(9, null);
                ps.setString(10, null);
                ps.setString(11, ((CorteYEstilismo)mascota).getEstiloCorte());
                ps.setBoolean(12, ((CorteYEstilismo)mascota).isRequiereCortarUnas());
            }
            ps.setString(13, mascota.getCodigo());
            ps.executeUpdate();
            if(ps.executeUpdate() == 0){
                throw new SQLException("No se encontró la atención para actualizar (código inexistente).");
            }
        }
    }
}

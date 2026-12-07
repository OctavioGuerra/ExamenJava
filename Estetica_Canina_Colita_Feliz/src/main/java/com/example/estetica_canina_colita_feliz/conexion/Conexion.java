package com.example.estetica_canina_colita_feliz.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/colita_feliz";
    private static final String USER = "root";
    private static final String PASS = "";


    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }



    //Creacion de main para testear la conexion con MySQL
    public static void main(String[] args){
        try(Connection con = getConnection()){
            System.out.println("Conectado a mysql");
        }
        catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}

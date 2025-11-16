
package com.ies9021.snr.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

public class Conexion {
    // 🔒 Datos de conexión (final = constantes)
    private static final String URL = "jdbc:mysql://ies9021.edu.ar:3306/ies9021_SNR";
    private static final String USER = "ies9021_userdb";
    private static final String PASS = "Xsw23edc.2025";

    // Método que devuelve una conexión lista para usar
    public static Connection getConnection() {
        Connection con = null;
        try {
            // Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Abrir la conexión
            con = DriverManager.getConnection(URL, USER, PASS);

        } catch (Exception e) {
            System.out.println("❌ Error en la conexión: " + e.getMessage());
        }
        return con;
    }
}
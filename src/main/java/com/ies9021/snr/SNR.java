
package com.ies9021.snr;

import java.sql.Connection;
import java.sql.SQLException;
import com.ies9021.snr.config.DbConnection;
import com.ies9021.snr.dao.DiccionarioDAO;
import com.ies9021.snr.model.Diccionario;
import java.time.LocalDateTime;


public class SNR {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
                // 
                try (Connection conn = DbConnection.getConnection()) {
            if (conn != null) {
                System.out.println("Se conecto a la base de datos");
            } else {
                System.out.println("No se conecto papa");
            }
        } catch (SQLException e) {
            System.err.println("Error al conectar :  " + e.getMessage());
        }
                
         DiccionarioDAO dao = new DiccionarioDAO();

        // Insertar
        Diccionario nuevo = new Diccionario();
        nuevo.setWord("prohibido");
        nuevo.setIdUserCreate(1);
        nuevo.setIdUserUpdate(1);
        nuevo.setDateCreate(LocalDateTime.now());
        nuevo.setDateUpdate(LocalDateTime.now());
        dao.insertar(nuevo);

        // Listar
        dao.listar().forEach(d -> 
            System.out.println(d.getIdDiccionario() + " - " + d.getWord())
        );         

       
    }
}

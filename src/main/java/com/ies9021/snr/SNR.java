
package com.ies9021.snr;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;
import com.ies9021.snr.config.Conexion;
import com.ies9021.snr.dao.DictionaryDAO;
import com.ies9021.snr.model.Dictionary;
import com.ies9021.snr.controller.CRUD;
import java.time.LocalDateTime;



public class SNR {

    public static void main(String[] args) {
                // 
                try (Connection conn = Conexion.getConnection()) {
            if (conn != null) {
                System.out.println("Se conecto a la base de datos");
            } else {
                System.out.println("No se conecto papa");
            }
        } catch (SQLException e) {
            System.err.println("Error al conectar :  " + e.getMessage());
        }
                
                CRUD formulariodic = new CRUD();
                
                formulariodic.setVisible(true);
                
                
       

       
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ies9021.snr.dao;

import com.ies9021.snr.config.Conexion;
import com.ies9021.snr.model.Dictionary;
import com.ies9021.snr.service.IDictionaryDAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import java.util.*;

// Clase DAO = Data Access Object (Objeto de Acceso a Datos)
// Aquí se definen los métodos CRUD (Create, Read, Update, Delete)
public class DictionaryDAO implements IDictionaryDAO {

    private void cerrarconexion(ResultSet rs, PreparedStatement ps, Connection con) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar recursos: " + e.getMessage());
        }
    }

    // Validacion para saber si una palabra existe
    @Override
    public boolean existePalabra(String word) {
        String sql = "SELECT COUNT(*) FROM diccionary WHERE word = ?";
        Connection con = null;        // Conexión con la base de datos
        PreparedStatement ps = null;  // Objeto para ejecutar consultas SQL con parámetros
        ResultSet rs = null;
        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, word);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            System.out.println("Error en existePalabra: " + e.getMessage());
        } finally {
            cerrarconexion(rs, ps, con);
        }
        return false;
    }

    // Guardar
    // Agrega un nuevo registro a la tabla
    @Override
    public boolean add(Dictionary d) {
        Connection con = null;        // Conexión con la base de datos
        PreparedStatement ps = null;  // Objeto para ejecutar consultas SQL con parámetros
        ResultSet rs = null;          // Objeto que guarda el resultado de una consulta select
        // Consulta SQL: insertamos la palabra y el usuario creador, 
        // la fecha se pone automáticamente con NOW()
        String sql = "INSERT INTO diccionary(word, id_user_create, date_create) VALUES (?, ?, NOW())";
        try {
            con = Conexion.getConnection(); // Conectamos a la BD
            ps = con.prepareStatement(sql); // Preparamos la consulta
            ps.setString(1, d.getWord());   // Primer parámetro: la palabra
            ps.setInt(2, d.getId_user_create()); // Segundo parámetro: usuario creador
            ps.executeUpdate();             // Ejecutamos la consulta
            return true; // Si todo salió bien
        } catch (Exception e) {
            System.out.println("Error en add: " + e.getMessage());
            return false; // Si hubo error
        } finally {
            cerrarconexion(rs, ps, con);
        }
    }

    // ----------------- READ -----------------
    // Listar todos los registros de la tabla
    @Override
    public List<Dictionary> listar() {
        List<Dictionary> lista = new ArrayList<>();

        Connection con = null;        // Conexión con la base de datos
        PreparedStatement ps = null;  // Objeto para ejecutar consultas SQL con parámetros
        ResultSet rs = null;          // Objeto que guarda el resultado de una consulta select

        String sql = "SELECT * FROM diccionary";
        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery(); // Ejecutamos SELECT
            while (rs.next()) {
                // Creamos un objeto Dictionary por cada fila encontrada
                Dictionary d = new Dictionary();
                d.setId_diccionary(rs.getInt("id_diccionary"));
                d.setWord(rs.getString("word"));
                d.setId_user_create(rs.getInt("id_user_create"));
                d.setId_user_update(rs.getInt("id_user_update"));
                d.setDate_create(rs.getTimestamp("date_create"));
                d.setDate_update(rs.getTimestamp("date_update"));
                lista.add(d); // Lo agregamos a la lista
            }
        } catch (Exception e) {
            System.out.println("Error en listar: " + e.getMessage());
        } finally {

            cerrarconexion(rs, ps, con);

        }
        return lista; // Devolvemos la lista completa
    }
    // Listar los ultimos 10 registros de una tabla

    @Override
    public List<Dictionary> listarLast() {
        List<Dictionary> lista = new ArrayList<>();
        Connection con = null;        // Conexión con la base de datos
        PreparedStatement ps = null;  // Objeto para ejecutar consultas SQL con parámetros
        ResultSet rs = null;          // Objeto que guarda el resultado de una consulta select
        String sql = "SELECT * FROM diccionary ORDER BY id_diccionary DESC LIMIT 10";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Dictionary d = new Dictionary();
                d.setId_diccionary(rs.getInt("id_diccionary"));
                d.setWord(rs.getString("word"));
                d.setId_user_create(rs.getInt("id_user_create"));
                d.setId_user_update(rs.getInt("id_user_update"));
                d.setDate_create(rs.getTimestamp("date_create"));
                d.setDate_update(rs.getTimestamp("date_update"));
                lista.add(d);
            }

        } catch (Exception e) {
            System.out.println("Error en listar: " + e.getMessage());
        } finally {
            cerrarconexion(rs, ps, con);

        }
        return lista;
    }

    //  UPDATE 
    // Esto es pa modificar un registro que ya existe.
    @Override
    public boolean update(Dictionary d) {

        String sql = "UPDATE diccionaryt SET word=?, id_user_update=?, date_update=NOW() WHERE id _diccionary=?";
        Connection con = null;        // Conexión con la base de datos
        PreparedStatement ps = null;  // Objeto para ejecutar consultas SQL con parámetros
        ResultSet rs = null;          // Objeto que guarda el resultado de una consulta select

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, d.getWord());       //  Nueva palabra, le pasamos como 
            ps.setInt(2, d.getId_user_update());// Usuario que modificó
            ps.setInt(3, d.getId_diccionary()); // ID del registro a modificar
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error en update: " + e.getMessage());
            return false;
        } finally {
            cerrarconexion(rs, ps, con);
        }
    }

    // ----------------- DELETE -----------------
    // Eliminar un registro por su ID
    @Override
    public boolean delete(int id) {

        String sql = "DELETE FROM diccionary WHERE id_diccionary=?";
        Connection con = null;        // Conexión con la base de datos
        PreparedStatement ps = null;  // Objeto para ejecutar consultas SQL con parámetros
        ResultSet rs = null;          // Objeto que guarda el resultado de una consulta select

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id); // Indicamos qué registro eliminar
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error en delete: " + e.getMessage());
            return false;
        } finally {
            cerrarconexion(rs, ps, con);
        }
    }
}

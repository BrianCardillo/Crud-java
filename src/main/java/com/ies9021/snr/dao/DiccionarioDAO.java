/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ies9021.snr.dao;

import com.ies9021.snr.config.DbConnection;
import com.ies9021.snr.model.Diccionario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DiccionarioDAO {

    // INSERT
    public void insertar(Diccionario d) {
        String sql = "INSERT INTO diccionary (word, id_user_create, id_user_update, date_create, date_update) " +
                     "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getWord());
            ps.setInt(2, d.getIdUserCreate());
            ps.setInt(3, d.getIdUserUpdate());
            ps.setTimestamp(4, Timestamp.valueOf(d.getDateCreate()));
            ps.setTimestamp(5, Timestamp.valueOf(d.getDateUpdate()));

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SELECT (listar todo)
    public List<Diccionario> listar() {
        List<Diccionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM diccionary";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Diccionario d = new Diccionario();
                d.setIdDiccionario(rs.getInt("id_diccionary"));
                d.setWord(rs.getString("word"));
                d.setIdUserCreate(rs.getInt("id_user_create"));
                d.setIdUserUpdate(rs.getInt("id_user_update"));
                d.setDateCreate(rs.getTimestamp("date_create").toLocalDateTime());
                d.setDateUpdate(rs.getTimestamp("date_update").toLocalDateTime());
                lista.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // UPDATE
    public void actualizar(Diccionario d) {
        String sql = "UPDATE diccionary SET word=?, id_user_update=?, date_update=? WHERE id_diccionary=?";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getWord());
            ps.setInt(2, d.getIdUserUpdate());
            ps.setTimestamp(3, Timestamp.valueOf(d.getDateUpdate()));
            ps.setInt(4, d.getIdDiccionario());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void eliminar(int id) {
        String sql = "DELETE FROM diccionary WHERE id_diccionary=?";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
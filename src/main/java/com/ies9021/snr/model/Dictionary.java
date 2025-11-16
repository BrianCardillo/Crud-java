/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ies9021.snr.model;


import java.util.Date;

// Clase que representa un registro de la tabla "diccionary"
public class Dictionary {
    // Atributos que corresponden a las columnas de la tabla
    private int id_diccionary;    // Identificador único (PK)
    private String word;          // Palabra
    private int id_user_create;   // Usuario que creó el registro
    private int id_user_update;   // Usuario que actualizó el registro
    private Date date_create;     // Fecha de creación
    private Date date_update;     // Fecha de última modificación

    // Métodos GET y SET → permiten acceder y modificar los atributos
    public int getId_diccionary() {
        return id_diccionary;
    }

    public void setId_diccionary(int id_diccionary) {
        this.id_diccionary = id_diccionary;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public int getId_user_create() {
        return id_user_create;
    }

    public void setId_user_create(int id_user_create) {
        this.id_user_create = id_user_create;
    }

    public int getId_user_update() {
        return id_user_update;
    }

    public void setId_user_update(int id_user_update) {
        this.id_user_update = id_user_update;
    }

    public Date getDate_create() {
        return date_create;
    }

    public void setDate_create(Date date_create) {
        this.date_create = date_create;
    }

    public Date getDate_update() {
        return date_update;
    }

    public void setDate_update(Date date_update) {
        this.date_update = date_update;
    }
}
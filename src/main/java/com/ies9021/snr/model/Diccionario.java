/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ies9021.snr.model;



import java.time.LocalDateTime;

/**
 *
 * @author Gama
 */
public class Diccionario {
    

    private int idDiccionario;
    private String word;
    private int idUserCreate;
    private int idUserUpdate;
    private LocalDateTime dateCreate;
    private LocalDateTime dateUpdate;

    // Constructor vacío
    public Diccionario() {}

    // Constructor con todos los campos
    public Diccionario(int idDiccionario, String word, int idUserCreate, int idUserUpdate,
                       LocalDateTime dateCreate, LocalDateTime dateUpdate) {
        this.idDiccionario = idDiccionario;
        this.word = word;
        this.idUserCreate = idUserCreate;
        this.idUserUpdate = idUserUpdate;
        this.dateCreate = dateCreate;
        this.dateUpdate = dateUpdate;
    }

    // Getters y Setters
    public int getIdDiccionario() {
        return idDiccionario;
    }

    public void setIdDiccionario(int idDiccionario) {
        this.idDiccionario = idDiccionario;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public int getIdUserCreate() {
        return idUserCreate;
    }

    public void setIdUserCreate(int idUserCreate) {
        this.idUserCreate = idUserCreate;
    }

    public int getIdUserUpdate() {
        return idUserUpdate;
    }

    public void setIdUserUpdate(int idUserUpdate) {
        this.idUserUpdate = idUserUpdate;
    }

    public LocalDateTime getDateCreate() {
        return dateCreate;
    }

    public void setDateCreate(LocalDateTime dateCreate) {
        this.dateCreate = dateCreate;
    }

    public LocalDateTime getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(LocalDateTime dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    
}

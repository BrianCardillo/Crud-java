/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ies9021.snr.model;

// Clase que representa un registro de la tabla "user"
public class User {
    // Atributos que corresponden a las columnas de la tabla
    private int id_user;       // Identificador único (PK, autoincremental)
    private String name;       // Nombre del usuario
    private String last_name;  // Apellido del usuario

    // Constructor vacío → requerido por frameworks y útil para instanciación
    public User() {
    }

    // Constructor con parámetros (opcional)
    public User(int id_user, String name, String last_name) {
        this.id_user = id_user;
        this.name = name;
        this.last_name = last_name;
    }

    // Métodos GET y SET → encapsulan el acceso a los atributos
    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    // Método opcional: devuelve el nombre completo
    public String getFullName() {
        return name + " " + last_name;
    }

    // Método opcional: útil para depuración o logs
    @Override
    public String toString() {
        return "User{" +
                "id_user=" + id_user +
                ", name='" + name + '\'' +
                ", last_name='" + last_name + '\'' +
                '}';
    }
}

package com.example.ap_listar;

public class Rol {
    public String nombre;
    public String descripcion;
    public int Id;


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getId() {
        return Id;
    }
    public void setId(int id) {
        Id = id;
    }

    @Override
    public String toString() {
        return nombre + " - " + descripcion;
    }
}

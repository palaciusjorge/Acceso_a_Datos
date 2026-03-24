package org.example.model;

public class Curso {
    private int id;
    private String nombre;
    private String profesor;
    private int creditos;

    public Curso(){}

    public Curso(int id, String nombre, String profesor, int creditos) {
        this.id = id;
        this.nombre = nombre;
        this.profesor = profesor;
        this.creditos = creditos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProfesor() {
        return profesor;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }
    @Override
    public String toString() {
        return "Curso{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", profesor='" + profesor + '\'' +
                ", creditos=" + creditos +
                '}';
    }
}

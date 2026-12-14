package com.example.veterinaria_nolotraigasaqui.model;
// RUT del dueño
// Nombre completo
// Teléfono
public class Duenio implements Identificable{
    private String rut;
    private String nombrecompleto;
    private String telefono;

    public Duenio() {
    }

    public Duenio(String rut, String nombrecompleto, String telefono) {
        this.rut = rut;
        this.nombrecompleto = nombrecompleto;
        this.telefono = telefono;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombrecompleto() {
        return nombrecompleto;
    }

    public void setNombrecompleto(String nombrecompleto) {
        this.nombrecompleto = nombrecompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Duenio{" +
                "rut='" + rut + '\'' +
                ", nombrecompleto='" + nombrecompleto + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
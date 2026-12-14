package com.example.veterinaria_nolotraigasaqui.model;

public final class Perro extends Mascotas {

    private String tamano;
    private String niveldeactividad;

    public Perro(int id, String nombre, String especie,
                 String raza, int edad, String genero,
                 int peso, String estado, String tipo,
                 String rutdeldueno, int precio,
                 String tamano, String niveldeactividad) {

        super(id, nombre, especie, raza, edad, genero,
                peso, estado, tipo, rutdeldueno, precio);

        this.tamano = tamano;
        this.niveldeactividad = niveldeactividad;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public String getNiveldeactividad() {
        return niveldeactividad;
    }

    public void setNiveldeactividad(String niveldeactividad) {
        this.niveldeactividad = niveldeactividad;
    }

}
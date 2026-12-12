package com.example.veterinaria_nolotraigasaqui.model;

public class Perro extends Mascotas {
    String tipo_perro;

    public Perro(String tipo_perro) {
        this.tipo_perro = tipo_perro;
    }

    public Perro(int id, int precio, String nombre, String especie, String raza, int edad, String genero, String nombredueno, String telefonodueno, int peso, String estado, String tipo, String tamano, String niveldeactividad, String tipodepelaje, String tipodecomida, String rutdeldueno, String tipo_perro) {
        super(id, precio, nombre, especie, raza, edad, genero, nombredueno, telefonodueno, peso, estado, tipo, tamano, niveldeactividad, tipodepelaje, tipodecomida, rutdeldueno);
        this.tipo_perro = tipo_perro;
    }

    public String getTipo_perro() {
        return tipo_perro;
    }

    public void setTipo_perro(String tipo_perro) {
        this.tipo_perro = tipo_perro;
    }

    @Override
    public String toString() {
        return "Perro{" +
                "tipo_perro='" + tipo_perro + '\'' +
                '}';
    }
}

package com.example.veterinaria_nolotraigasaqui.model;

public final class Pajaro extends Mascotas {
    String tipo_pajaro;

    public Pajaro(String tipo_pajaro) {
        super(id, precio, nombre, especie, raza, edad, genero, nombredueno, telefonodueno, peso, estado, tipo, tamano, niveldeactividad, tipodepelaje, tipodecomida, rutdeldueno);
        this.tipo_pajaro = tipo_pajaro;
    }

    public Pajaro(int id, int precio, String nombre, String especie, String raza, int edad, String genero, String nombredueno, String telefonodueno, int peso, String estado, String tipo, String tamano, String niveldeactividad, String tipodepelaje, String tipodecomida, String rutdeldueno, String tipo_pajaro) {
        super(id, precio, nombre, especie, raza, edad, genero, nombredueno, telefonodueno, peso, estado, tipo, tamano, niveldeactividad, tipodepelaje, tipodecomida, rutdeldueno);
        this.tipo_pajaro = tipo_pajaro;
    }

    public String getTipo_pajaro() {
        return tipo_pajaro;
    }

    public void setTipo_pajaro(String tipo_pajaro) {
        this.tipo_pajaro = tipo_pajaro;
    }

    @Override
    public String toString() {
        return "Pajaro{" +
                "tipo_pajaro='" + tipo_pajaro + '\'' +
                '}';
    }
}

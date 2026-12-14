
package com.example.veterinaria_nolotraigasaqui.model;

public final class Gato extends Mascotas {

    private String tipo_gato;

    public Gato(int id, int precio, String nombre, String especie,
                String raza, int edad, String genero,
                String nombredueno, String telefonodueno,
                int peso, String estado, String tipo,
                String tamano, String niveldeactividad,
                String tipodepelaje, String tipodecomida,
                String rutdeldueno, String tipo_gato) {

        super(id, nombre, especie, raza, edad, genero,
                nombredueno, telefonodueno, peso, estado,
                tipo, tamano, niveldeactividad,
                tipodepelaje, tipodecomida, rutdeldueno, precio);

        this.tipo_gato = tipo_gato;
    }

    public String getTipo_gato() {
        return tipo_gato;
    }

    public void setTipo_gato(String tipo_gato) {
        this.tipo_gato = tipo_gato;
    }

    @Override
    public String toString() {
        return "Gato{" +
                "tipo_gato='" + tipo_gato + '\'' +
                '}';
    }
}

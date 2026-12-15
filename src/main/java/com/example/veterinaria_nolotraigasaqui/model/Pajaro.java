package com.example.veterinaria_nolotraigasaqui.model;

public final class Pajaro extends Mascotas {

    private int tamano_cm;
    private String tipodecomida;

    public Pajaro(int id, String nombre, String especie,
                  String raza, int edad, String genero,
                  int peso, String estado, String tipo,
                  String rutdeldueno, int precio,
                  int tamano_cm, String tipodecomida) {

        super(id, nombre, especie, raza, edad, genero,
                peso, estado, tipo, rutdeldueno, precio);

        this.tamano_cm = tamano_cm;
        this.tipodecomida = tipodecomida;
    }

    public int getTamano_cm() {
        return tamano_cm;
    }

    public void setTamano_cm(int tamano_cm) {
        this.tamano_cm = tamano_cm;
    }

    public String getTipodecomida() {
        return tipodecomida;
    }

    public void setTipodecomida(String tipodecomida) {
        this.tipodecomida = tipodecomida;
    }
    @Override
    public int calcularPrecio() {
        int precio = 20000;
        if (this.tamano_cm > 40) {
            precio += 5000;
        }
        return precio;
    }
}
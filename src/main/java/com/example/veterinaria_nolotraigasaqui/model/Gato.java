package com.example.veterinaria_nolotraigasaqui.model;

public final class Gato extends Mascotas {

    private String estilo_vida;
    private String tipodepelaje;

    public Gato(int id, String nombre, String especie,
                String raza, int edad, String genero,
                int peso, String estado, String tipo,
                String rutdeldueno, int precio,
                String estilo_vida, String tipodepelaje) {

        super(id, nombre, especie, raza, edad, genero,
                peso, estado, tipo, rutdeldueno, precio);

        this.estilo_vida = estilo_vida;
        this.tipodepelaje = tipodepelaje;
    }

    public String getEstilo_vida() {
        return estilo_vida;
    }

    public void setEstilo_vida(String estilo_vida) {
        this.estilo_vida = estilo_vida;
    }

    public String getTipodepelaje() {
        return tipodepelaje;
    }

    public void setTipodepelaje(String tipodepelaje) {
        this.tipodepelaje = tipodepelaje;
    }
    @Override
    public int calcularPrecio() {
        int precio = 16000;
        if (this.estilo_vida.equalsIgnoreCase("outdoor")) {
            precio += 4000;
        }
        return precio;
    }
}
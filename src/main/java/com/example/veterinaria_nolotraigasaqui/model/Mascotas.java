package com.example.veterinaria_nolotraigasaqui.model;
// ID
// Nombre
// Especie
// Raza
// Edad
// Género
// Nombre del dueño
// Teléfono del dueño
// Peso
// Estado
// Tipo
// Tamaño
// Nivel de actividad
// Estilo de vida
// Tipo de pelaje
// Tipo de comida
// RUT del dueño
public class Mascotas {
private int id;
private String nombre;
private String especie;
private String raza;
private int edad;
private String genero;
private String nombredueno;
private String telefonodueno;
private int peso;
private String estado;
private String tipo;
private String tamano;
private String niveldeactividad;
private String tipodepelaje;
private String tipodecomida;
private String rutdeldueno;

    public Mascotas() {
    }

    public Mascotas(int id, int precio,
                    String nombre, String especie,
                    String raza, int edad,
                    String genero, String nombredueno, String telefonodueno, int peso,
                    String estado, String tipo, String tamano, String niveldeactividad,
                    String tipodepelaje, String tipodecomida, String rutdeldueno) {

        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.genero = genero;
        this.nombredueno = nombredueno;
        this.telefonodueno = telefonodueno;
        this.peso = peso;
        this.estado = estado;
        this.tipo = tipo;
        this.tamano = tamano;
        this.niveldeactividad = niveldeactividad;
        this.tipodepelaje = tipodepelaje;
        this.tipodecomida = tipodecomida;
        this.rutdeldueno = rutdeldueno;
    }
// Getters y setters

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}

    public String getEspecie() {return especie;}
    public void setEspecie(String especie) {this.especie = especie;}

    public String getRaza() {return raza;}
    public void setRaza(String raza) {this.raza = raza;}

    public int getEdad() {return edad;}
    public void setEdad(int edad) {this.edad = edad;}

    public String getGenero() {return genero;}
    public void setGenero(String genero) {this.genero = genero;}

    public String getNombredueno() {return nombredueno;}
    public void setNombredueno(String nombredueno) {this.nombredueno = nombredueno;}

    public String getTelefonodueno() {return telefonodueno;}
    public void setTelefonodueno(String telefonodueno) {this.telefonodueno = telefonodueno;}

    public int getPeso() {return peso;}
    public void setPeso(int peso) {this.peso = peso;}

    public String getEstado() {return estado;}
    public void setEstado(String estado) {this.estado = estado;}

    public String getTipo() {return tipo;}
    public void setTipo(String tipo) {this.tipo = tipo;}

    public String getTamano() {return tamano;}
    public void setTamano(String tamano) {this.tamano = tamano;}

    public String getNiveldeactividad() {return niveldeactividad;}
    public void setNiveldeactividad(String niveldeactividad) {this.niveldeactividad = niveldeactividad;}

    public String getTipodepelaje() {return tipodepelaje;}
    public void setTipodepelaje(String tipodepelaje) {this.tipodepelaje = tipodepelaje;}

    public String getTipodecomida() {return tipodecomida;}
    public void setTipodecomida(String tipodecomida) {this.tipodecomida = tipodecomida;}

    public String getRutdeldueno() {return rutdeldueno;}
    public void setRutdeldueno(String rutdeldueno) {this.rutdeldueno = rutdeldueno;}
}

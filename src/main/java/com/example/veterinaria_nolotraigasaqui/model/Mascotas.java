package com.example.veterinaria_nolotraigasaqui.model;
// ID
// Nombre
// Especie
// Raza
// Edad
// Género
// Peso
// Estado
// Tipo
// RUT del dueño
// Precio


public abstract class Mascotas {

    // Atributos comunes de todas las mascotas
    private int id;
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private String genero;
    private int peso;
    private String estado;
    private String tipo;
    private String rutdeldueno;
    private int precio;

    // Constructor
    public Mascotas(int id, String nombre, String especie,
                    String raza, int edad, String genero,
                    int peso, String estado, String tipo,
                    String rutdeldueno, int precio) {

        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.genero = genero;
        this.peso = peso;
        this.estado = estado;
        this.tipo = tipo;
        this.rutdeldueno = rutdeldueno;
        this.precio = precio;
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

    public int getPeso() {return peso;}
    public void setPeso(int peso) {this.peso = peso;}

    public String getEstado() {return  estado;}
    public void setEstado(String estado) {this.estado = estado;}

    public String getTipo() {return tipo;}
    public void setTipo(String tipo) {this.tipo = tipo;}

    public String getRutdeldueno() {return rutdeldueno;}
    public void setRutdeldueno(String rutdeldueno) {this.rutdeldueno = rutdeldueno;}

    public int getPrecio() {return precio;}
    public void setPrecio(int precio) {this.precio = precio;}
}



package com.example.veterinaria_nolotraigasaqui.model;

import java.util.Date;

// ID
// ID mascota
// Fecha
// Motivo
// Diagnóstico
// Tratamiento
// Veterinario
// Precio

public class Consultas {

    private int id;
    private int idmascota;
    private Date fecha;
    private String motivo;
    private String diagnostico;
    private String tratamiento;
    private String veterinario;
    private int precio;


    public Consultas() {
    }


    public Consultas(int id, int idmascota, Date fecha,
                     String motivo, String diagnostico,
                     String tratamiento, String veterinario,
                     int precio) {

        this.id = id;
        this.idmascota = idmascota;
        this.fecha = fecha;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.veterinario = veterinario;
        this.precio = precio;
    }

    // Getters y Setters

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public int getIdmascota() {return idmascota;}
    public void setIdmascota(int idmascota) {this.idmascota = idmascota;}

    public Date getFecha() {return fecha;}
    public void setFecha(Date fecha) {this.fecha = fecha;}

    public String getMotivo() {return motivo;}
    public void setMotivo(String motivo) {this.motivo = motivo;}

    public String getDiagnostico() {return diagnostico;}
    public void setDiagnostico(String diagnostico) {this.diagnostico = diagnostico;}

    public String getTratamiento() {return tratamiento;}
    public void setTratamiento(String tratamiento) {this.tratamiento = tratamiento;}

    public String getVeterinario() {return veterinario;}
    public void setVeterinario(String veterinario) {this.veterinario = veterinario;}

    public int getPrecio() {return precio;}
    public void setPrecio(int precio) {this.precio = precio;}
}

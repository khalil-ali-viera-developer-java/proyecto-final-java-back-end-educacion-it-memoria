package com.educacionit.gestorpersonas.model;

// IMPORTO LOCALDATE;
import java.time.LocalDate;

public class Dni { // INICIO CLASE DNI;

    // ESTADO: ATRIBUTOS;
    private String foto;
    private String numeroDni;
    private String numeroTramite;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;

    // COMPORTAMIENTO: CONSTRUCTORES - MÉTODOS;
    // CONSTRUCTOR POR DEFECTO;
    public Dni() {

    }

    // CONSTRUCTOR PARAMETRIZADO;
    public Dni(
            String foto,
            String numeroDni,
            String numeroTramite,
            LocalDate fechaEmision,
            LocalDate fechaVencimiento) {
        this.foto = foto;
        this.numeroDni = numeroDni;
        this.numeroTramite = numeroTramite;
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
    }

    // GETTERS Y SETTERS;
    // foto;
    public String getFoto() {
        return this.foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    // numeroDni;
    public String getNumeroDni() {
        return this.numeroDni;
    }

    public void setNumeroDni(String numeroDni) {
        this.numeroDni = numeroDni;
    }

    // numeroTramite;
    public String getNumeroTramite() {
        return this.numeroTramite;
    }

    public void setNumeroTramite(String numeroTramite) {
        this.numeroTramite = numeroTramite;
    }

    // fechaEmision;
    public LocalDate getFechaEmision() {
        return this.fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    // fechaVencimiento;
    public LocalDate getFechaVencimiento() {
        return this.fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    // toString();
    @Override
    public String toString() {
        return "Dni{" +
                "foto=" + foto +
                ", numeroDni=" + numeroDni +
                ", numeroTramite=" + numeroTramite +
                ", fechaEmision=" + fechaEmision +
                ", fechaVencimiento=" + fechaVencimiento +
                '}';
    }

} // FINAL CLASE DNI;

package com.educacionit.gestorpersonas.model;

public class Direccion { // INICIO CLASE DIRECCION;

    // ESTADO: ATRIBUTOS;
    private String calle;
    private String ciudad;
    private String codigoPosta;

    // COMPORTAMIENTO: CONSTRUCTORES - MÉTODOS;
    // CONSTRUCTOR POR DEFECTO;
    public Direccion() {

    }

    // CONSTRUCTOR PARAMETRIZADO;
    public Direccion(
            String calle,
            String ciudad,
            String codigoPostal) {
        this.calle = calle;
        this.ciudad = ciudad;
        this.codigoPosta = codigoPostal;
    }

    // GETTERS Y SETTERS;
    // calle;
    public String getCalle() {
        return this.calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    // ciudad;
    public String getCiudad() {
        return this.ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    // codigoPosta;
    public String getCodigoPostal() {
        return this.codigoPosta;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPosta = codigoPostal;
    }

} // FINAL CLASE DIRECCION;

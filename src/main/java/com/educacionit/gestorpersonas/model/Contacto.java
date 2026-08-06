package com.educacionit.gestorpersonas.model;

public class Contacto { // INICIO CLASE CONTACTO;

    // ESTADO: ATRIBUTOS;
    private String telefonoFijo;
    private String telefonoCelular;
    private String email;

    // COMPORTAMIENTO: CONSTRUCTORES - MÉTODOS;
    // CONSTRUCTOR POR DEFECTO;
    public Contacto() {

    }

    // CONSTRUCTOR PARAMETRIZADO;
    public Contacto(
            String telefonoFijo,
            String telefonoCelular,
            String email) {
        this.telefonoFijo = telefonoFijo;
        this.telefonoCelular = telefonoCelular;
        this.email = email;
    }

    // GETTERS Y SETTERS;
    // telefonoFijo;
    public String getTelefonoFijo() {
        return this.telefonoFijo;
    }

    public void setTelefonoFijo(String telefonoFijo) {
        this.telefonoFijo = telefonoFijo;
    }

    // telefonoCelular;
    public String getTelefonoCelular() {
        return this.telefonoCelular;
    }

    public void setTelefonoCelular(String telefonoCelular) {
        this.telefonoCelular = telefonoCelular;
    }

    // email;
    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // toString();
    @Override
    public String toString() {
        return "Contacto{" +
                "telefonoFijo=" + telefonoFijo +
                ", telefonoCelular=" + telefonoCelular +
                ", email=" + email +
                '}';
    }

} // FINAL CLASE CONTACTO;

package com.educacionit.gestorpersonas.model;

// IMPORTO LOCALDATE;
import java.time.LocalDate;

// IMPORTO DNI;
import com.educacionit.gestorpersonas.model.Dni;

// IMPORTO CONTACTO;
import com.educacionit.gestorpersonas.model.Contacto;

// IMPORTO DIRECCION;
import com.educacionit.gestorpersonas.model.Direccion;

// IMPORTO OBJECTS;
import java.util.Objects;

public class Persona { // INICIO CLASE PERSONA;

    // ESTADO: ATRIBUTOS;
    private Long id;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
    private Dni dni;
    private Contacto contacto;
    private Direccion direccion;

    // COMPORTAMIENTO: CONSTRUCTORES - MÉTODOS;
    // CONSTRUCTOR POR DEFECTO;
    public Persona() {

    }

    // CONSTRUCTOR PARAMETRIZADO;
    public Persona(
            String nombre,
            String apellido,
            LocalDate fechaNacimiento,
            Dni dni,
            Contacto contacto,
            Direccion direccion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.dni = dni;
        this.contacto = contacto;
        this.direccion = direccion;
    }

    public Persona(
            Long id,
            String nombre,
            String apellido,
            LocalDate fechaNacimiento,
            Dni dni,
            Contacto contacto,
            Direccion direccion) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.dni = dni;
        this.contacto = contacto;
        this.direccion = direccion;
    }

    // GETTERS Y SETTERS;
    // id;
    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // nombre;
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // apellido;
    public String getApellido() {
        return this.apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    // fechaNacimiento;
    public LocalDate getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    // dni;
    public Dni getDni() {
        return this.dni;
    }

    public void setDni(Dni dni) {
        this.dni = dni;
    }

    // contacto;
    public Contacto getContacto() {
        return this.contacto;
    }

    public void setContacto(Contacto contacto) {
        this.contacto = contacto;
    }

    // direccion;
    public Direccion getDireccion() {
        return this.direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    // EQUALS(Object);
    @Override
    public boolean equals(Object object) {

        if (this == object) {
            return true;
        }

        if (object == null || getClass() != object.getClass()) {
            return false;
        }

        Persona persona = (Persona) object;

        return Objects.equals(this.id, persona.getId());

    }

    // hashCode();
    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // toString();
    @Override
    public String toString() {
        return "Persona{" +
                "id=" + id +
                ", nombre=" + nombre +
                ", apellido=" + apellido +
                ", fechaNacimiento=" + fechaNacimiento +
                ", dni=" + dni +
                ", contacto=" + contacto +
                ", direccion=" + direccion +
                '}';
    }

} // FINAL CLASE PERSONA;

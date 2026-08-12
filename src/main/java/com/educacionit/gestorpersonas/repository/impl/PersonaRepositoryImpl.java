package com.educacionit.gestorpersonas.repository.impl;

// IMPORTO LIST;
import java.util.List;

// IMPORTO PERSONA;
import com.educacionit.gestorpersonas.model.Persona;

// IMPORTO ARRAYLIST;
import java.util.ArrayList;

// IMPORTO PERSONAREPOSITORY;
import com.educacionit.gestorpersonas.repository.PersonaRepository;

// IMPORTO OPTIONAL;
import java.util.Optional;

// IMPORTO REPOSITORY;
import org.springframework.stereotype.Repository;

// IMPORTO OBJECTS;
import java.util.Objects;

@Repository
public class PersonaRepositoryImpl implements PersonaRepository { // INICIO CLASE PERSONAREPOSITORYIMPL;

    // ESTADO: ATRIBUTOS;
    private List<Persona> listaPersonas = new ArrayList<>();
    private Long count = 0L;

    // COMPORTAMIENTO: CONSTRUCTORES - MÉTODOS;
    // CONSTRUCTOR POR DEFECTO;

    // CONSTRUCTOR PARAMETRIZADO;

    // MÉTODOS;
    // findAll();
    @Override
    public List<Persona> findAllRepository() {
        return new ArrayList<>(this.listaPersonas);
    }

    // findById(ID);
    @Override
    public Optional<Persona> findByIdRepository(Long id) {

        for (Persona persona : this.listaPersonas) {

            if (Objects.equals(persona.getId(), id)) {

                return Optional.of(persona);

            }

        }

        return Optional.empty();

    }

    // findByDni(DNI);
    @Override
    public Optional<Persona> findByDniRepository(String dni) {

        for (Persona persona : this.listaPersonas) {

            if (persona.getDni().getNumeroDni().equals(dni)) {

                return Optional.of(persona);

            }

        }

        return Optional.empty();
    }

    // save(ENTITY);
    @Override
    public Persona saveRepository(Persona persona) {

        count = count + 1;

        persona.setId(count);

        this.listaPersonas.add(persona);

        return persona;

    }

    // modifyById(ID, ENTITY);
    @Override
    public Optional<Persona> modifyByIdRepository(Long id, Persona persona) {

        Optional<Persona> optionalPersona = this.findByIdRepository(id);

        if (optionalPersona.isPresent()) {

            Persona personaModificada = optionalPersona.get();

            // PERSONA
            // nombre;
            personaModificada.setNombre(persona.getNombre());

            // apellido;
            personaModificada.setApellido(persona.getApellido());

            // fechaNacimiento;
            personaModificada.setFechaNacimiento(persona.getFechaNacimiento());

            // DNI;
            // foto;
            personaModificada.getDni().setFoto(persona.getDni().getFoto());

            // numeroDni;
            personaModificada.getDni().setNumeroDni(persona.getDni().getNumeroDni());

            // numeroTramite;
            personaModificada.getDni().setNumeroTramite(persona.getDni().getNumeroTramite());

            // fechaEmision;
            personaModificada.getDni().setFechaEmision(persona.getDni().getFechaEmision());

            // fechaVencimiento;
            personaModificada.getDni().setFechaVencimiento(persona.getDni().getFechaVencimiento());

            // CONTACTO;
            // telefonoFijo;
            personaModificada.getContacto().setTelefonoFijo(persona.getContacto().getTelefonoFijo());

            // telefonoCelular;
            personaModificada.getContacto().setTelefonoCelular(persona.getContacto().getTelefonoCelular());

            // email;
            personaModificada.getContacto().setEmail(persona.getContacto().getEmail());

            // DIRECCION;
            // calle;
            personaModificada.getDireccion().setCalle(persona.getDireccion().getCalle());

            // ciudad;
            personaModificada.getDireccion().setCiudad(persona.getDireccion().getCiudad());

            // codigoPostal;
            personaModificada.getDireccion().setCodigoPostal(persona.getDireccion().getCodigoPostal());

        }

        return optionalPersona;

    }

    // deleteById(ID);
    @Override
    public boolean deleteByIdRepository(Long id) {

        Optional<Persona> optionalPersona = this.findByIdRepository(id);

        if (optionalPersona.isPresent()) {

            this.listaPersonas.remove(optionalPersona.get());

            return true;

        }

        return false;
    }

} // FINAL CLASE PERSONAREPOSITORYIMPL;

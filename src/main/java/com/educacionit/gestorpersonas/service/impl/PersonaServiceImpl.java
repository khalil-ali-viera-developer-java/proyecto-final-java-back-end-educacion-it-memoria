package com.educacionit.gestorpersonas.service.impl;

// IMPORTO PERSONAREPOSITORY;
import com.educacionit.gestorpersonas.repository.PersonaRepository;

// IMPORTO PERSONASERVICE;
import com.educacionit.gestorpersonas.service.PersonaService;

// IMPORTO LIST;
import java.util.List;

// IMPORTO PERSONA;
import com.educacionit.gestorpersonas.model.Persona;

// IMPORTO PERSONAINVALIDEXCEPTION;
import com.educacionit.gestorpersonas.exception.PersonaInvalidException;

// IMPORTO PERSONANOTFOUNDEXCEPTION;
import com.educacionit.gestorpersonas.exception.PersonaNotFoundException;

// IMPORTO OPTIONAL;
import java.util.Optional;

public class PersonaServiceImpl implements PersonaService { // INICIO PERSONASERVICEIMPL;

    // ESTADO: ATRIBUTOS;
    private final PersonaRepository personaRepository;

    // COMPORTAMIENTO: CONSTRUCTORES - MÉTODOS;
    // CONSTRUCTOR POR DEFECTO;

    // CONSTRUCTOR PARAMETRIZADO;
    public PersonaServiceImpl(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    // MÉTODOS;
    // findAll();
    @Override
    public List<Persona> findAllService() {
        return this.personaRepository.findAllRepository();
    }

    // findById(ID);
    @Override
    public Persona findByIdService(Long id) throws PersonaNotFoundException {

        // VALIDAR ID;
        if (id == null) {
            throw new IllegalArgumentException("El id de la persona no puede ser nulo.");
        }

        if (id <= 0) {
            throw new IllegalArgumentException("El id de la persona tiene que ser positivo.");
        }

        Optional<Persona> optionalPersona = this.personaRepository.findByIdRepository(id);

        // SI PERSONA NO EXISTE;
        if (optionalPersona.isEmpty()) {
            throw new PersonaNotFoundException("La persona con id " + id + " no fue encontrada.");
        }

        // SI EXISTE RETORNA PERSONA;
        return optionalPersona.get();

    }

    // save(ENTITY);

    // VALIDAR DATOS DE PERSONA;
    // PERSONA;
    // nombre;
    // apellido;
    // fechaNacimiento;

    // DNI;
    // foto;
    // numeroDni;
    // numeroTramite;
    // fechaEmision;
    // fechaVencimiento;

    // CONTACTO;
    // telefonoFijo;
    // telefonoCelular;
    // email;

    // DIRECCION;
    // calle;
    // ciudad;
    // codigoPostal;

    // modifyById(ID, ENTITY);

    // deleteById(ID);

} // FINAL PERSONASERVICEIMPL;

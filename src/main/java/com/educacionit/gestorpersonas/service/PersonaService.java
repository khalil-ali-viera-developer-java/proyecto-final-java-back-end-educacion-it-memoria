package com.educacionit.gestorpersonas.service;

// IMPORTO LIST;
import java.util.List;

// IMPORTO PERSONA;
import com.educacionit.gestorpersonas.model.Persona;

// IMPORTO PERSONAINVALIDEXCEPTION;
import com.educacionit.gestorpersonas.exception.PersonaInvalidException;

// IMPORTO PERSONANOTFOUNDEXCEPTION;
import com.educacionit.gestorpersonas.exception.PersonaNotFoundException;

public interface PersonaService { // INICIO INTERFACE PERSONASERVICE;

    // MÉTODOS;
    // findAll();
    List<Persona> findAllService();

    // findById(ID);
    Persona findByIdService(Long id) throws PersonaNotFoundException;

    // save(ENTITY);
    Persona saveService(Persona persona);

    // modifyById(ID, ENTITY);
    Persona modifyByIdService(Long id, Persona persona) throws PersonaNotFoundException;

    // deleteById(ID);
    void deleteByIdService(Long id) throws PersonaNotFoundException;

} // FINAL INTERFACE PERSONASERVICE;

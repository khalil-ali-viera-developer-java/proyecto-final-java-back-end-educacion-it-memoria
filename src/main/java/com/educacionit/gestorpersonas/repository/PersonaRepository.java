package com.educacionit.gestorpersonas.repository;

// IMPORTO LIST;
import java.util.List;

// IMPORTO PERSONA;
import com.educacionit.gestorpersonas.model.Persona;

// IMPORTO OPTIONAL;
import java.util.Optional;

public interface PersonaRepository { // INICIO INTERFACE PERSONAREPOSITORY;

    // MÉTODOS;
    // findAll();
    List<Persona> findAllRepository();

    // findById(ID);
    Optional<Persona> findByIdRepository(Long id);

    // findByDni(DNI);
    Optional<Persona> findByDniRepository(String dni);

    // save(ENTITY);
    Persona saveRepository(Persona persona);

    // modifyById(ID, ENTITY);
    Optional<Persona> modifyByIdRepository(Long id, Persona persona);

    // deleteById(ID);
    boolean deleteByIdRepository(Long id);

} // FINAL INTERFACE PERSONAREPOSITORY;

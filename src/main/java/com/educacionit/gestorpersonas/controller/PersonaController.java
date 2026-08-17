package com.educacionit.gestorpersonas.controller;

// IMPORTO RESTCONTROLLER;
import org.springframework.web.bind.annotation.RestController;

// IMPORTO REQUESTMAPPING;
import org.springframework.web.bind.annotation.RequestMapping;

// IMPORTO AUTOWIRED;
import org.springframework.beans.factory.annotation.Autowired;

// IMPORTO GETMAPPING;
import org.springframework.web.bind.annotation.GetMapping;

// IMPORTO RESPONSEENTITY;
import org.springframework.http.ResponseEntity;

// IMPORTO PERSONASERVICE;
import com.educacionit.gestorpersonas.service.PersonaService;

// IMPORTO LIST;
import java.util.List;

// IMPORTO PERSONA;
import com.educacionit.gestorpersonas.model.Persona;

// IMPORTO PERSONANOTFOUNDEXCEPTION;
import com.educacionit.gestorpersonas.exception.PersonaNotFoundException;

// IMPORTO PATHVARIABLE;
import org.springframework.web.bind.annotation.PathVariable;

// IMPORTO HTTPSTATUS;
import org.springframework.http.HttpStatus;

// IMPORT POSTMAPPING;
import org.springframework.web.bind.annotation.PostMapping;

// IMPORTO REQUESTBODY;
import org.springframework.web.bind.annotation.RequestBody;

// IMPORTO PERSONAINVALIDEXCEPTION;
import com.educacionit.gestorpersonas.exception.PersonaInvalidException;

// IMPORTO PERSONAALREADYEXISTSEXCEPTION;
import com.educacionit.gestorpersonas.exception.PersonaAlreadyExistsException;

@RestController
@RequestMapping("/personas")
public class PersonaController { // INICIO CLASE PERSONACONTROLLER;

    // ESTADO: ATRIBUTOS;
    private final PersonaService personaService;

    // COMPORTAMIENTO: CONSTRUCTORES - MÉTODOS;
    // CONSTRUCTOR POR DEFECTO;

    // CONSTRUCTOR PARAMETRIZADO;
    public PersonaController(@Autowired PersonaService personaService) {
        this.personaService = personaService;
    }

    // MÉTODOS;
    // findAll();
    @GetMapping
    public ResponseEntity<List<Persona>> findAllController() {
        List<Persona> listaPersonasController = this.personaService.findAllService();
        return ResponseEntity.ok(listaPersonasController);
    }

    // findById(ID);
    @GetMapping("/{id}")
    public ResponseEntity<?> findByIdController(@PathVariable Long id) {

        try {

            Persona personaController = this.personaService.findByIdService(id);

            // RETURN HTTP 200 OK;
            return ResponseEntity.ok(personaController);

        } catch (IllegalArgumentException e) {

            // RETURN HTTP 400 BAD REQUEST;
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());

        } catch (PersonaNotFoundException e) {

            // RETURN HTTP 404 NOT FOUND;
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

        }

    }

    // save(ENTITY);
    @PostMapping
    public ResponseEntity<?> saveController(@RequestBody Persona persona) {

        try {

            Persona personaController = this.personaService.saveService(persona);

            // RETURN HTTP 201 CREATED;
            return ResponseEntity.status(HttpStatus.CREATED).body(personaController);

        } catch (PersonaInvalidException e) {

            // RETURN HTTP 400 BAD REQUEST;
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());

        } catch (PersonaAlreadyExistsException e) {

            // RETURN HTTP 409 CONFLICT;
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());

        }
    }

    // modifyById(ID, ENTITY);

    // deleteById(ID);

} // FINAL CLASE PERSONACONTROLLER;

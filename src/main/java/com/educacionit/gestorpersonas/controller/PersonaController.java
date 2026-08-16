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

    // save(ENTITY);

    // modifyById(ID, ENTITY);

    // deleteById(ID);

} // FINAL CLASE PERSONACONTROLLER;

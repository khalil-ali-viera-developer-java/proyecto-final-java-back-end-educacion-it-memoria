package com.educacionit.gestorpersonas.exception;

// LA PERSONA YA EXISTE;

public class PersonaAlreadyExistsException extends Exception { // INICIO PERSONAALREADYEXISTSEXCEPTION;

    public PersonaAlreadyExistsException() {

    }

    public PersonaAlreadyExistsException(String mensaje) {
        super(mensaje);
    }

} // FINAL PERSONAALREADYEXISTSEXCEPTION;

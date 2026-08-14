package com.educacionit.gestorpersonas.service.impl;

// IMPORTO PERSONAREPOSITORY;
import com.educacionit.gestorpersonas.repository.PersonaRepository;

// IMPORTO PERSONASERVICE;
import com.educacionit.gestorpersonas.service.PersonaService;

// IMPORTO LIST;
import java.util.List;

// IMPORTO PERSONA;
import com.educacionit.gestorpersonas.model.Persona;

// IMPORTO PERSONAALREADYEXISTSEXCEPTION;
import com.educacionit.gestorpersonas.exception.PersonaAlreadyExistsException;

// IMPORTO PERSONAINVALIDEXCEPTION;
import com.educacionit.gestorpersonas.exception.PersonaInvalidException;

// IMPORTO PERSONANOTFOUNDEXCEPTION;
import com.educacionit.gestorpersonas.exception.PersonaNotFoundException;

// IMPORTO OPTIONAL;
import java.util.Optional;

// IMPORTO AUTOWIRED;
import org.springframework.beans.factory.annotation.Autowired;

// IMPORTO SERVICE;
import org.springframework.stereotype.Service;

@Service
public class PersonaServiceImpl implements PersonaService { // INICIO PERSONASERVICEIMPL;

    // ESTADO: ATRIBUTOS;
    private final PersonaRepository personaRepository;

    // COMPORTAMIENTO: CONSTRUCTORES - MÉTODOS;
    // CONSTRUCTOR POR DEFECTO;

    // CONSTRUCTOR PARAMETRIZADO;
    public PersonaServiceImpl(@Autowired PersonaRepository personaRepository) {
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
    @Override
    public Persona saveService(Persona persona) throws PersonaInvalidException, PersonaAlreadyExistsException {

        // VALIDAR DATOS DE PERSONA;
        // PERSONA;
        if (persona == null) {
            throw new PersonaInvalidException("La persona no puede ser nula.");
        }

        // nombre;
        if (persona.getNombre() == null) {
            throw new PersonaInvalidException("El nombre de la persona no puede ser nulo.");
        }

        if (persona.getNombre().isBlank()) {
            throw new PersonaInvalidException(
                    "El nombre de la persona no puede estar vacio o tener espacios en blanco.");
        }

        // apellido;
        if (persona.getApellido() == null) {
            throw new PersonaInvalidException("El apellido de la persona no puede ser nulo.");
        }

        if (persona.getApellido().isBlank()) {
            throw new PersonaInvalidException(
                    "El apellido de la persona no puede estar vacio o tener espacios en blanco.");
        }

        // fechaNacimiento;
        if (persona.getFechaNacimiento() == null) {
            throw new PersonaInvalidException("La fecha de nacimiento de la persona no puede ser nula.");
        }

        // DNI;
        if (persona.getDni() == null) {
            throw new PersonaInvalidException("El dni no puede ser nulo.");
        }

        // foto;
        if (persona.getDni().getFoto() == null) {
            throw new PersonaInvalidException("La foto del dni no puede ser nula.");
        }

        // numeroDni;
        if (persona.getDni().getNumeroDni() == null) {
            throw new PersonaInvalidException("El número de dni no puede ser nulo.");
        }

        if (persona.getDni().getNumeroDni().isBlank()) {
            throw new PersonaInvalidException("El número de dni no puede estar vacio o tener espacios en blanco.");
        }

        if (!persona.getDni().getNumeroDni().matches("\\d{8}")) {
            throw new PersonaInvalidException("El número de dni debe tener exactamente 8 digitos.");
        }

        // numeroTramite;
        if (persona.getDni().getNumeroTramite() == null) {
            throw new PersonaInvalidException("El número de trámite del dni no puede ser nulo.");
        }

        if (persona.getDni().getNumeroTramite().isBlank()) {
            throw new PersonaInvalidException(
                    "El número de trámite del dni no puede estar vacio o tener espacios en blanco.");
        }

        if (!persona.getDni().getNumeroTramite().matches("\\d{11}")) {
            throw new PersonaInvalidException("El número de trámite del dni debe tener exactamente 11 digitos.");
        }

        // fechaEmision;
        if (persona.getDni().getFechaEmision() == null) {
            throw new PersonaInvalidException("La fecha de emisión del dni no puede ser nulo.");
        }

        // fechaVencimiento;
        if (persona.getDni().getFechaVencimiento() == null) {
            throw new PersonaInvalidException("La fecha de vencimiento del dni no puede ser nulo.");
        }

        if (!persona.getDni().getFechaVencimiento().isAfter(persona.getDni().getFechaEmision())) {
            throw new PersonaInvalidException(
                    "La fecha de vencimiento del dni debe ser posterior a la fecha de emisión.");
        }

        // CONTACTO;
        if (persona.getContacto() == null) {
            throw new PersonaInvalidException("El contacto no puede ser nulo.");
        }

        // telefonoFijo;
        if (persona.getContacto().getTelefonoFijo() == null) {
            throw new PersonaInvalidException("El teléfono fijo del contacto no puede ser nulo.");
        }

        if (persona.getContacto().getTelefonoFijo().isBlank()) {
            throw new PersonaInvalidException(
                    "El teléfono fijo del contacto no puede estar vacio o tener espacios en blanco.");
        }

        if (!persona.getContacto().getTelefonoFijo().matches("\\d{8}")) {
            throw new PersonaInvalidException("El teléfono fijo del contacto debe tener exactamente 8 digitos.");
        }

        // telefonoCelular;
        if (persona.getContacto().getTelefonoCelular() == null) {
            throw new PersonaInvalidException("El teléfono celular del contacto no puede ser nulo.");
        }

        if (persona.getContacto().getTelefonoCelular().isBlank()) {
            throw new PersonaInvalidException(
                    "El teléfono celular del contacto no puede estar vacio o tener espacios en blanco.");
        }

        if (!persona.getContacto().getTelefonoCelular().matches("\\d{11}")) {
            throw new PersonaInvalidException("El teléfono celular del contacto debe tener exactamente 11 digitos.");
        }

        // email;
        if (persona.getContacto().getEmail() == null) {
            throw new PersonaInvalidException("El email del contacto no puede ser nulo.");
        }

        if (persona.getContacto().getEmail().isBlank()) {
            throw new PersonaInvalidException("El email del contacto no puede estar vacio o tener espacios en blanco");
        }

        if (!persona.getContacto().getEmail().matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) {
            throw new PersonaInvalidException(
                    "El email del contacto no tiene un formato válido.");
        }

        // DIRECCION;
        if (persona.getDireccion() == null) {
            throw new PersonaInvalidException("La dirección no puede ser nula.");
        }

        // calle;
        if (persona.getDireccion().getCalle() == null) {
            throw new PersonaInvalidException("La calle de la dirección no puede ser nula.");
        }

        if (persona.getDireccion().getCalle().isBlank()) {
            throw new PersonaInvalidException(
                    "La calle de la dirección no puede estar vacia o tener espacios en blanco.");
        }

        // ciudad;
        if (persona.getDireccion().getCiudad() == null) {
            throw new PersonaInvalidException("La ciudad de la dirección no puede ser nula.");
        }

        if (persona.getDireccion().getCiudad().isBlank()) {
            throw new PersonaInvalidException(
                    "La ciudad de la dirección no puede estar vacia o tener espacios en blanco.");
        }

        if (!persona.getDireccion().getCiudad().matches("[\\p{L}]+")) {
            throw new PersonaInvalidException("La ciudad de la dirección solo puede tener letras.");
        }

        // codigoPostal;
        if (persona.getDireccion().getCodigoPostal() == null) {
            throw new PersonaInvalidException("El código postal de la dirección no puede ser nulo.");
        }

        if (persona.getDireccion().getCodigoPostal().isBlank()) {
            throw new PersonaInvalidException(
                    "El código postal de la dirección no puede estar vacio o tener espacios en blanco.");
        }

        if (!persona.getDireccion().getCodigoPostal().matches("\\d{4}")) {
            throw new PersonaInvalidException("El código postal de la dirección debe tener exactamente 4 digitos.");
        }

        // VALIDAR SI PERSONA EXISTE POR DNI;
        Optional<Persona> optionalPersona = this.personaRepository.findByDniRepository(persona.getDni().getNumeroDni());

        if (optionalPersona.isPresent()) {
            throw new PersonaAlreadyExistsException(
                    "La persona con el dni: " + persona.getDni().getNumeroDni() + " ya esta registrada.");
        }

        return this.personaRepository.saveRepository(persona);

    }

    // modifyById(ID, ENTITY);
    @Override
    public Persona modifyByIdService(Long id, Persona persona)
            throws PersonaInvalidException, PersonaNotFoundException {

        // VALIDAR ID;
        if (id == null) {
            throw new IllegalArgumentException("El id de la persona no puede ser nulo.");
        }

        if (id <= 0) {
            throw new IllegalArgumentException("El id de la persona tiene que ser positivo.");
        }

        // VALIDAR DATOS VALIDOS DE LA PERSONA;
        // PERSONA;
        if (persona == null) {
            throw new PersonaInvalidException("La persona no puede ser nula.");
        }

        // nombre;
        if (persona.getNombre() == null) {
            throw new PersonaInvalidException("El nombre de la persona no puede ser nulo.");
        }

        if (persona.getNombre().isBlank()) {
            throw new PersonaInvalidException(
                    "El nombre de la persona no puede estar vacio o tener espacios en blanco.");
        }

        // apellido;
        if (persona.getApellido() == null) {
            throw new PersonaInvalidException("El apellido de la persona no puede ser nulo.");
        }

        if (persona.getApellido().isBlank()) {
            throw new PersonaInvalidException(
                    "El apellido de la persona no puede estar vacio o tener espacios en blanco.");
        }

        // fechaNacimiento;
        if (persona.getFechaNacimiento() == null) {
            throw new PersonaInvalidException("La fecha de nacimiento de la persona no puede ser nula.");
        }

        // DNI;
        if (persona.getDni() == null) {
            throw new PersonaInvalidException("El dni no puede ser nulo.");
        }

        // foto;
        if (persona.getDni().getFoto() == null) {
            throw new PersonaInvalidException("La foto del dni no puede ser nula.");
        }

        // numeroDni;
        if (persona.getDni().getNumeroDni() == null) {
            throw new PersonaInvalidException("El número de dni no puede ser nulo.");
        }

        if (persona.getDni().getNumeroDni().isBlank()) {
            throw new PersonaInvalidException("El número de dni no puede estar vacio o tener espacios en blanco.");
        }

        if (!persona.getDni().getNumeroDni().matches("\\d{8}")) {
            throw new PersonaInvalidException("El número de dni debe tener exactamente 8 digitos.");
        }

        // numeroTramite;
        if (persona.getDni().getNumeroTramite() == null) {
            throw new PersonaInvalidException("El número de trámite del dni no puede ser nulo.");
        }

        if (persona.getDni().getNumeroTramite().isBlank()) {
            throw new PersonaInvalidException(
                    "El número de trámite del dni no puede estar vacio o tener espacios en blanco.");
        }

        if (!persona.getDni().getNumeroTramite().matches("\\d{11}")) {
            throw new PersonaInvalidException("El número de trámite del dni debe tener exactamente 11 digitos.");
        }

        // fechaEmision;
        if (persona.getDni().getFechaEmision() == null) {
            throw new PersonaInvalidException("La fecha de emisión del dni no puede ser nulo.");
        }

        // fechaVencimiento;
        if (persona.getDni().getFechaVencimiento() == null) {
            throw new PersonaInvalidException("La fecha de vencimiento del dni no puede ser nulo.");
        }

        if (!persona.getDni().getFechaVencimiento().isAfter(persona.getDni().getFechaEmision())) {
            throw new PersonaInvalidException(
                    "La fecha de vencimiento del dni debe ser posterior a la fecha de emisión.");
        }

        // CONTACTO;
        if (persona.getContacto() == null) {
            throw new PersonaInvalidException("El contacto no puede ser nulo.");
        }

        // telefonoFijo;
        if (persona.getContacto().getTelefonoFijo() == null) {
            throw new PersonaInvalidException("El teléfono fijo del contacto no puede ser nulo.");
        }

        if (persona.getContacto().getTelefonoFijo().isBlank()) {
            throw new PersonaInvalidException(
                    "El teléfono fijo del contacto no puede estar vacio o tener espacios en blanco.");
        }

        if (!persona.getContacto().getTelefonoFijo().matches("\\d{8}")) {
            throw new PersonaInvalidException("El teléfono fijo del contacto debe tener exactamente 8 digitos.");
        }

        // telefonoCelular;
        if (persona.getContacto().getTelefonoCelular() == null) {
            throw new PersonaInvalidException("El teléfono celular del contacto no puede ser nulo.");
        }

        if (persona.getContacto().getTelefonoCelular().isBlank()) {
            throw new PersonaInvalidException(
                    "El teléfono celular del contacto no puede estar vacio o tener espacios en blanco.");
        }

        if (!persona.getContacto().getTelefonoCelular().matches("\\d{11}")) {
            throw new PersonaInvalidException("El teléfono celular del contacto debe tener exactamente 11 digitos.");
        }

        // email;
        if (persona.getContacto().getEmail() == null) {
            throw new PersonaInvalidException("El email del contacto no puede ser nulo.");
        }

        if (persona.getContacto().getEmail().isBlank()) {
            throw new PersonaInvalidException("El email del contacto no puede estar vacio o tener espacios en blanco");
        }

        if (!persona.getContacto().getEmail().matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) {
            throw new PersonaInvalidException(
                    "El email del contacto no tiene un formato válido.");
        }

        // DIRECCION;
        if (persona.getDireccion() == null) {
            throw new PersonaInvalidException("La dirección no puede ser nula.");
        }

        // calle;
        if (persona.getDireccion().getCalle() == null) {
            throw new PersonaInvalidException("La calle de la dirección no puede ser nula.");
        }

        if (persona.getDireccion().getCalle().isBlank()) {
            throw new PersonaInvalidException(
                    "La calle de la dirección no puede estar vacia o tener espacios en blanco.");
        }

        // ciudad;
        if (persona.getDireccion().getCiudad() == null) {
            throw new PersonaInvalidException("La ciudad de la dirección no puede ser nula.");
        }

        if (persona.getDireccion().getCiudad().isBlank()) {
            throw new PersonaInvalidException(
                    "La ciudad de la dirección no puede estar vacia o tener espacios en blanco.");
        }

        if (!persona.getDireccion().getCiudad().matches("[\\p{L}]+")) {
            throw new PersonaInvalidException("La ciudad de la dirección solo puede tener letras.");
        }

        // codigoPostal;
        if (persona.getDireccion().getCodigoPostal() == null) {
            throw new PersonaInvalidException("El código postal de la dirección no puede ser nulo.");
        }

        if (persona.getDireccion().getCodigoPostal().isBlank()) {
            throw new PersonaInvalidException(
                    "El código postal de la dirección no puede estar vacio o tener espacios en blanco.");
        }

        if (!persona.getDireccion().getCodigoPostal().matches("\\d{4}")) {
            throw new PersonaInvalidException("El código postal de la dirección debe tener exactamente 4 digitos.");
        }

        // VALIDAR QUE LA PERSONA EXISTA;
        Optional<Persona> optionalPersona = this.personaRepository.modifyByIdRepository(id, persona);

        if (optionalPersona.isEmpty()) {
            throw new PersonaNotFoundException("La persona con id " + id + " no fue encontrada.");
        }

        Persona personaModificada = optionalPersona.get();

        return personaModificada;

    }

    // deleteById(ID);
    @Override
    public void deleteByIdService(Long id) throws PersonaNotFoundException {

        // VALIDAR ID;
        if (id == null) {
            throw new IllegalArgumentException("El id de la persona no puede ser nulo.");
        }

        if (id <= 0) {
            throw new IllegalArgumentException("El id de la persona tiene que ser positivo.");
        }

        // VALIDAR QUE LA PERSONA EXISTA;

        boolean delete = this.personaRepository.deleteByIdRepository(id);

        if (!delete) {
            throw new PersonaNotFoundException("La persona con id " + id + " no fue encontrada.");
        }

    }

} // FINAL PERSONASERVICEIMPL;

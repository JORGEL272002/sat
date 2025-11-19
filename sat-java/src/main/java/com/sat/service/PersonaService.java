package com.sat.service;

import com.sat.entity.Persona;
import com.sat.exception.BadRequestException;
import com.sat.exception.ResourceNotFoundException;
import com.sat.repository.PersonaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio para gestión de Personas
 */
@Service
@RequiredArgsConstructor
@Transactional
public class PersonaService {

    private final PersonaRepository personaRepository;

    public List<Persona> findAll() {
        return personaRepository.findAll();
    }

    public Page<Persona> findAll(Pageable pageable) {
        return personaRepository.findAll(pageable);
    }

    public Persona findById(Long id) {
        return personaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Persona", "id", id));
    }

    public Persona findByCarnet(String carnet) {
        return personaRepository.findByCarnet(carnet)
                .orElseThrow(() -> new ResourceNotFoundException("Persona", "carnet", carnet));
    }

    public List<Persona> findByEstadoTrue() {
        return personaRepository.findByEstadoTrue();
    }

    public Persona create(Persona persona) {
        if (personaRepository.existsByCarnet(persona.getCarnet())) {
            throw new BadRequestException("Ya existe una persona con el carnet: " + persona.getCarnet());
        }
        return personaRepository.save(persona);
    }

    public Persona update(Long id, Persona personaDetails) {
        Persona persona = findById(id);

        if (!persona.getCarnet().equals(personaDetails.getCarnet()) &&
                personaRepository.existsByCarnet(personaDetails.getCarnet())) {
            throw new BadRequestException("Ya existe una persona con el carnet: " + personaDetails.getCarnet());
        }

        persona.setNombres(personaDetails.getNombres());
        persona.setApellidoPat(personaDetails.getApellidoPat());
        persona.setApellidoMat(personaDetails.getApellidoMat());
        persona.setCarnet(personaDetails.getCarnet());
        persona.setDireccion(personaDetails.getDireccion());
        persona.setTelefono(personaDetails.getTelefono());
        persona.setCorreo(personaDetails.getCorreo());
        persona.setFechaNacimiento(personaDetails.getFechaNacimiento());
        persona.setEstado(personaDetails.getEstado());

        return personaRepository.save(persona);
    }

    public void delete(Long id) {
        Persona persona = findById(id);
        personaRepository.delete(persona);
    }
}

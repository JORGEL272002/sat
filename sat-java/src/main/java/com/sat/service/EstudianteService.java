package com.sat.service;

import com.sat.entity.Estudiante;
import com.sat.exception.BadRequestException;
import com.sat.exception.ResourceNotFoundException;
import com.sat.repository.EstudianteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio para gestión de Estudiantes
 */
@Service
@RequiredArgsConstructor
@Transactional
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public List<Estudiante> findAll() {
        return estudianteRepository.findAll();
    }

    public Page<Estudiante> findAll(Pageable pageable) {
        return estudianteRepository.findAll(pageable);
    }

    public Estudiante findById(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante", "id", id));
    }

    public List<Estudiante> findByEstadoTrue() {
        return estudianteRepository.findByEstadoTrue();
    }

    public List<Estudiante> findByProgramaAcademico(Long programaId) {
        return estudianteRepository.findByProgramaAcademicoId(programaId);
    }

    public Estudiante create(Estudiante estudiante) {
        if (estudianteRepository.existsByNumeroMatricula(estudiante.getNumeroMatricula())) {
            throw new BadRequestException("Ya existe un estudiante con el número de matrícula: " + estudiante.getNumeroMatricula());
        }
        return estudianteRepository.save(estudiante);
    }

    public Estudiante update(Long id, Estudiante estudianteDetails) {
        Estudiante estudiante = findById(id);

        if (!estudiante.getNumeroMatricula().equals(estudianteDetails.getNumeroMatricula()) &&
                estudianteRepository.existsByNumeroMatricula(estudianteDetails.getNumeroMatricula())) {
            throw new BadRequestException("Ya existe un estudiante con el número de matrícula: " + estudianteDetails.getNumeroMatricula());
        }

        estudiante.setPersona(estudianteDetails.getPersona());
        estudiante.setProgramaAcademico(estudianteDetails.getProgramaAcademico());
        estudiante.setNumeroMatricula(estudianteDetails.getNumeroMatricula());
        estudiante.setFechaInscripcion(estudianteDetails.getFechaInscripcion());
        estudiante.setEstado(estudianteDetails.getEstado());

        return estudianteRepository.save(estudiante);
    }

    public void delete(Long id) {
        Estudiante estudiante = findById(id);
        estudianteRepository.delete(estudiante);
    }
}

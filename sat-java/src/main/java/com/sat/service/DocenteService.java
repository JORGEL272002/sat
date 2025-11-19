package com.sat.service;

import com.sat.entity.Docente;
import com.sat.exception.BadRequestException;
import com.sat.exception.ResourceNotFoundException;
import com.sat.repository.DocenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio para gestión de Docentes
 */
@Service
@RequiredArgsConstructor
@Transactional
public class DocenteService {

    private final DocenteRepository docenteRepository;

    public List<Docente> findAll() {
        return docenteRepository.findAll();
    }

    public Page<Docente> findAll(Pageable pageable) {
        return docenteRepository.findAll(pageable);
    }

    public Docente findById(Long id) {
        return docenteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Docente", "id", id));
    }

    public List<Docente> findByEstadoTrue() {
        return docenteRepository.findByEstadoTrue();
    }

    public Docente create(Docente docente) {
        if (docenteRepository.existsByNumeroItem(docente.getNumeroItem())) {
            throw new BadRequestException("Ya existe un docente con el número de item: " + docente.getNumeroItem());
        }
        return docenteRepository.save(docente);
    }

    public Docente update(Long id, Docente docenteDetails) {
        Docente docente = findById(id);

        if (!docente.getNumeroItem().equals(docenteDetails.getNumeroItem()) &&
                docenteRepository.existsByNumeroItem(docenteDetails.getNumeroItem())) {
            throw new BadRequestException("Ya existe un docente con el número de item: " + docenteDetails.getNumeroItem());
        }

        docente.setPersona(docenteDetails.getPersona());
        docente.setNumeroItem(docenteDetails.getNumeroItem());
        docente.setEspecialidad(docenteDetails.getEspecialidad());
        docente.setTipoContrato(docenteDetails.getTipoContrato());
        docente.setEstado(docenteDetails.getEstado());

        return docenteRepository.save(docente);
    }

    public void delete(Long id) {
        Docente docente = findById(id);
        docenteRepository.delete(docente);
    }
}

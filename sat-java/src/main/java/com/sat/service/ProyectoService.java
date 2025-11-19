package com.sat.service;

import com.sat.entity.Proyecto;
import com.sat.exception.ResourceNotFoundException;
import com.sat.repository.ProyectoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio para gestión de Proyectos
 */
@Service
@RequiredArgsConstructor
@Transactional
public class ProyectoService {

    private final ProyectoRepository proyectoRepository;

    public List<Proyecto> findAll() {
        return proyectoRepository.findAll();
    }

    public Page<Proyecto> findAll(Pageable pageable) {
        return proyectoRepository.findAll(pageable);
    }

    public Proyecto findById(Long id) {
        return proyectoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto", "id", id));
    }

    public List<Proyecto> findByEstudiante(Long estudianteId) {
        return proyectoRepository.findByEstudianteId(estudianteId);
    }

    public List<Proyecto> findByDocenteGuia(Long docenteId) {
        return proyectoRepository.findByDocenteGuiaId(docenteId);
    }

    public Proyecto create(Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }

    public Proyecto update(Long id, Proyecto proyectoDetails) {
        Proyecto proyecto = findById(id);

        proyecto.setDocenteGuia(proyectoDetails.getDocenteGuia());
        proyecto.setDocenteRevisor(proyectoDetails.getDocenteRevisor());
        proyecto.setEstudiante(proyectoDetails.getEstudiante());
        proyecto.setTitulo(proyectoDetails.getTitulo());
        proyecto.setLineaInvestigacion(proyectoDetails.getLineaInvestigacion());
        proyecto.setAreaConocimiento(proyectoDetails.getAreaConocimiento());
        proyecto.setCalificacion(proyectoDetails.getCalificacion());
        proyecto.setFechaEntrega(proyectoDetails.getFechaEntrega());
        proyecto.setFechaDefensa(proyectoDetails.getFechaDefensa());
        proyecto.setResumen(proyectoDetails.getResumen());
        proyecto.setObservacion(proyectoDetails.getObservacion());

        return proyectoRepository.save(proyecto);
    }

    public void delete(Long id) {
        Proyecto proyecto = findById(id);
        proyectoRepository.delete(proyecto);
    }
}

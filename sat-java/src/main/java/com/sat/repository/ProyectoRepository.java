package com.sat.repository;

import com.sat.entity.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad Proyecto
 */
@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto, Long>, JpaSpecificationExecutor<Proyecto> {
    
    List<Proyecto> findByEstudianteId(Long estudianteId);
    
    List<Proyecto> findByDocenteGuiaId(Long docenteId);
    
    List<Proyecto> findByDocenteRevisorId(Long docenteId);
    
    List<Proyecto> findByLineaInvestigacion(String lineaInvestigacion);
}

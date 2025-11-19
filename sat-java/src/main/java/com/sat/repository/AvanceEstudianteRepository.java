package com.sat.repository;

import com.sat.entity.AvanceEstudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad AvanceEstudiante
 */
@Repository
public interface AvanceEstudianteRepository extends JpaRepository<AvanceEstudiante, Long>, JpaSpecificationExecutor<AvanceEstudiante> {
    
    List<AvanceEstudiante> findByEstudianteId(Long estudianteId);
    
    List<AvanceEstudiante> findByModuloId(Long moduloId);
    
    List<AvanceEstudiante> findByEstado(String estado);
}

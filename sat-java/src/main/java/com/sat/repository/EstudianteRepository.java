package com.sat.repository;

import com.sat.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Estudiante
 */
@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long>, JpaSpecificationExecutor<Estudiante> {
    
    Optional<Estudiante> findByNumeroMatricula(String numeroMatricula);
    
    List<Estudiante> findByEstadoTrue();
    
    List<Estudiante> findByProgramaAcademicoId(Long programaAcademicoId);
    
    List<Estudiante> findByPersonaId(Long personaId);
    
    boolean existsByNumeroMatricula(String numeroMatricula);
}

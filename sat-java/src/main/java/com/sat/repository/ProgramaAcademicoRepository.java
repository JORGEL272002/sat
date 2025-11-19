package com.sat.repository;

import com.sat.entity.ProgramaAcademico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad ProgramaAcademico
 */
@Repository
public interface ProgramaAcademicoRepository extends JpaRepository<ProgramaAcademico, Long>, JpaSpecificationExecutor<ProgramaAcademico> {
    
    Optional<ProgramaAcademico> findByCodigo(String codigo);
    
    List<ProgramaAcademico> findByEstadoTrue();
    
    List<ProgramaAcademico> findByFacultad(String facultad);
    
    boolean existsByCodigo(String codigo);
}

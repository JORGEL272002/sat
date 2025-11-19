package com.sat.repository;

import com.sat.entity.Docente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Docente
 */
@Repository
public interface DocenteRepository extends JpaRepository<Docente, Long>, JpaSpecificationExecutor<Docente> {
    
    Optional<Docente> findByNumeroItem(String numeroItem);
    
    List<Docente> findByEstadoTrue();
    
    List<Docente> findByPersonaId(Long personaId);
    
    boolean existsByNumeroItem(String numeroItem);
}

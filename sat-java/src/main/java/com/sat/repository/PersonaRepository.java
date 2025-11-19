package com.sat.repository;

import com.sat.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Persona
 */
@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long>, JpaSpecificationExecutor<Persona> {
    
    Optional<Persona> findByCarnet(String carnet);
    
    List<Persona> findByEstadoTrue();
    
    boolean existsByCarnet(String carnet);
}

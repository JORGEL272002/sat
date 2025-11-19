package com.sat.repository;

import com.sat.entity.Metodologia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para la entidad Metodologia
 */
@Repository
public interface MetodologiaRepository extends JpaRepository<Metodologia, Long>, JpaSpecificationExecutor<Metodologia> {
    
    Optional<Metodologia> findByNombre(String nombre);
    
    boolean existsByNombre(String nombre);
}

package com.sat.repository;

import com.sat.entity.Modulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Modulo
 */
@Repository
public interface ModuloRepository extends JpaRepository<Modulo, Long>, JpaSpecificationExecutor<Modulo> {
    
    Optional<Modulo> findByCodigo(String codigo);
    
    List<Modulo> findByDocenteId(Long docenteId);
    
    List<Modulo> findByMetodologiaId(Long metodologiaId);
    
    boolean existsByCodigo(String codigo);
}

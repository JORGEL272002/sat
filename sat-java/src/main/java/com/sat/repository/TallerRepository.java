package com.sat.repository;

import com.sat.entity.Taller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad Taller
 */
@Repository
public interface TallerRepository extends JpaRepository<Taller, Long>, JpaSpecificationExecutor<Taller> {
    
    List<Taller> findByMetodologiaId(Long metodologiaId);
    
    List<Taller> findByTipoTaller(String tipoTaller);
}

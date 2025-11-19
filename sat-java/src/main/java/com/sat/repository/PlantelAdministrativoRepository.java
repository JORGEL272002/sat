package com.sat.repository;

import com.sat.entity.PlantelAdministrativo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad PlantelAdministrativo
 */
@Repository
public interface PlantelAdministrativoRepository extends JpaRepository<PlantelAdministrativo, Long>, JpaSpecificationExecutor<PlantelAdministrativo> {
    
    List<PlantelAdministrativo> findByEstadoTrue();
    
    List<PlantelAdministrativo> findByPersonaId(Long personaId);
    
    List<PlantelAdministrativo> findByUnidad(String unidad);
}

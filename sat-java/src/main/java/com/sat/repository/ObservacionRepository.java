package com.sat.repository;

import com.sat.entity.Observacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad Observacion
 */
@Repository
public interface ObservacionRepository extends JpaRepository<Observacion, Long>, JpaSpecificationExecutor<Observacion> {
    
    List<Observacion> findByEstudianteId(Long estudianteId);
    
    List<Observacion> findByAutor(String autor);
}

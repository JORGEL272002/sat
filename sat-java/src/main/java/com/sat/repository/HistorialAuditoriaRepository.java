package com.sat.repository;

import com.sat.entity.HistorialAuditoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad HistorialAuditoria
 */
@Repository
public interface HistorialAuditoriaRepository extends JpaRepository<HistorialAuditoria, Long>, JpaSpecificationExecutor<HistorialAuditoria> {
    
    List<HistorialAuditoria> findByEntidadAfectada(String entidadAfectada);
    
    List<HistorialAuditoria> findByUsuario(String usuario);
}

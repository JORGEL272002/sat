package com.sat.repository;

import com.sat.entity.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repositorio para la entidad Pago
 */
@Repository
public interface PagoRepository extends JpaRepository<Pago, Long>, JpaSpecificationExecutor<Pago> {
    
    List<Pago> findByEstudianteId(Long estudianteId);
    
    @Query("SELECT SUM(p.monto) FROM Pago p WHERE p.estudiante.id = :estudianteId")
    BigDecimal sumMontoByEstudianteId(Long estudianteId);
}

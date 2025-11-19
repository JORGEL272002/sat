package com.sat.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Entidad HistorialAuditoria - Representa el historial de auditoría del sistema
 */
@Entity
@Table(name = "historial_auditoria")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class HistorialAuditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La entidad afectada es obligatoria")
    @Size(max = 255, message = "La entidad afectada no puede exceder 255 caracteres")
    @Column(name = "entidad_afectada", nullable = false)
    private String entidadAfectada;

    @NotBlank(message = "La descripción de la operación es obligatoria")
    @Size(max = 255, message = "La descripción de la operación no puede exceder 255 caracteres")
    @Column(name = "descripcion_operacion", nullable = false)
    private String descripcionOperacion;

    @NotBlank(message = "La fecha de operación es obligatoria")
    @Size(max = 255, message = "La fecha de operación no puede exceder 255 caracteres")
    @Column(name = "fecha_operacion", nullable = false)
    private String fechaOperacion;

    @NotBlank(message = "El usuario es obligatorio")
    @Size(max = 255, message = "El usuario no puede exceder 255 caracteres")
    @Column(nullable = false)
    private String usuario;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

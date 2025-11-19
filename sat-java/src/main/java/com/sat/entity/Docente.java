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
 * Entidad Docente - Representa docentes del sistema
 */
@Entity
@Table(name = "docente")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Docente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "per_id", nullable = false)
    private Persona persona;

    @NotBlank(message = "El número de item es obligatorio")
    @Size(max = 255, message = "El número de item no puede exceder 255 caracteres")
    @Column(name = "numero_item", nullable = false)
    private String numeroItem;

    @NotBlank(message = "La especialidad es obligatoria")
    @Size(max = 255, message = "La especialidad no puede exceder 255 caracteres")
    @Column(nullable = false)
    private String especialidad;

    @NotBlank(message = "El tipo de contrato es obligatorio")
    @Size(max = 255, message = "El tipo de contrato no puede exceder 255 caracteres")
    @Column(name = "tipo_contrato", nullable = false)
    private String tipoContrato;

    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT false")
    private Boolean estado = false;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

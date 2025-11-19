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

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad Taller - Representa talleres de metodologías
 */
@Entity
@Table(name = "taller")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Taller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 255, message = "El título no puede exceder 255 caracteres")
    @Column(nullable = false)
    private String titulo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_metodologia", nullable = false)
    private Metodologia metodologia;

    @NotBlank(message = "El tipo de taller es obligatorio")
    @Size(max = 255, message = "El tipo de taller no puede exceder 255 caracteres")
    @Column(name = "tipo_taller", nullable = false)
    private String tipoTaller;

    @NotBlank(message = "La evaluación final es obligatoria")
    @Size(max = 255, message = "La evaluación final no puede exceder 255 caracteres")
    @Column(name = "evaluacion_final", nullable = false)
    private String evaluacionFinal;

    @NotBlank(message = "La duración es obligatoria")
    @Size(max = 255, message = "La duración no puede exceder 255 caracteres")
    @Column(nullable = false)
    private String duracion;

    @Size(max = 255, message = "El resultado no puede exceder 255 caracteres")
    private String resultado;

    @Column(name = "fecha_realizacion")
    private LocalDate fechaRealizacion;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

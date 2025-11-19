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
 * Entidad PlantelAdministrativo - Representa personal administrativo
 */
@Entity
@Table(name = "plantel_administrativo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class PlantelAdministrativo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "per_id", nullable = false)
    private Persona persona;

    @NotBlank(message = "El cargo es obligatorio")
    @Size(max = 255, message = "El cargo no puede exceder 255 caracteres")
    @Column(nullable = false)
    private String cargo;

    @NotBlank(message = "La unidad es obligatoria")
    @Size(max = 255, message = "La unidad no puede exceder 255 caracteres")
    @Column(nullable = false)
    private String unidad;

    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT false")
    private Boolean estado = false;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

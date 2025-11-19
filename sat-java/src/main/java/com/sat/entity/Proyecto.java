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
 * Entidad Proyecto - Representa proyectos de tesis
 */
@Entity
@Table(name = "proyecto")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_docente_guia", nullable = false)
    private Docente docenteGuia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_docente_revisor", nullable = false)
    private Docente docenteRevisor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estudiante", nullable = false)
    private Estudiante estudiante;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 255, message = "El título no puede exceder 255 caracteres")
    @Column(nullable = false)
    private String titulo;

    @NotBlank(message = "La línea de investigación es obligatoria")
    @Size(max = 255, message = "La línea de investigación no puede exceder 255 caracteres")
    @Column(name = "linea_investigacion", nullable = false)
    private String lineaInvestigacion;

    @NotBlank(message = "El área de conocimiento es obligatoria")
    @Size(max = 255, message = "El área de conocimiento no puede exceder 255 caracteres")
    @Column(name = "area_conocimiento", nullable = false)
    private String areaConocimiento;

    @Size(max = 255, message = "La calificación no puede exceder 255 caracteres")
    private String calificacion;

    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;

    @Column(name = "fecha_defensa")
    private LocalDate fechaDefensa;

    @Column(columnDefinition = "TEXT")
    private String resumen;

    @Column(columnDefinition = "TEXT")
    private String observacion;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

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
 * Entidad ProgramaAcademico - Representa programas académicos
 */
@Entity
@Table(name = "programa_academico")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class ProgramaAcademico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El código es obligatorio")
    @Size(max = 255, message = "El código no puede exceder 255 caracteres")
    @Column(nullable = false)
    private String codigo;

    @NotBlank(message = "El nombre del programa es obligatorio")
    @Size(max = 255, message = "El nombre del programa no puede exceder 255 caracteres")
    @Column(name = "nombre_programa", nullable = false)
    private String nombrePrograma;

    @NotBlank(message = "La modalidad es obligatoria")
    @Size(max = 255, message = "La modalidad no puede exceder 255 caracteres")
    @Column(nullable = false)
    private String modalidad;

    @NotBlank(message = "La facultad es obligatoria")
    @Size(max = 255, message = "La facultad no puede exceder 255 caracteres")
    @Column(nullable = false)
    private String facultad;

    @NotBlank(message = "El nivel es obligatorio")
    @Size(max = 255, message = "El nivel no puede exceder 255 caracteres")
    @Column(nullable = false)
    private String nivel;

    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT false")
    private Boolean estado = false;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

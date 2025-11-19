package com.sat.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad Persona - Representa información personal base
 */
@Entity
@Table(name = "persona")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(max = 255, message = "Los nombres no pueden exceder 255 caracteres")
    @Column(nullable = false)
    private String nombres;

    @Size(max = 255, message = "El apellido paterno no puede exceder 255 caracteres")
    @Column(name = "apellidopat")
    private String apellidoPat;

    @Size(max = 255, message = "El apellido materno no puede exceder 255 caracteres")
    @Column(name = "apellidomat")
    private String apellidoMat;

    @NotBlank(message = "El carnet es obligatorio")
    @Size(max = 15, message = "El carnet no puede exceder 15 caracteres")
    @Column(nullable = false, length = 15)
    private String carnet;

    @Size(max = 100, message = "La dirección no puede exceder 100 caracteres")
    @Column(length = 100)
    private String direccion;

    @Size(max = 15, message = "El teléfono no puede exceder 15 caracteres")
    @Column(length = 15)
    private String telefono;

    @Email(message = "El correo debe ser válido")
    @Size(max = 100, message = "El correo no puede exceder 100 caracteres")
    @Column(length = 100)
    private String correo;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT true")
    private Boolean estado = true;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /**
     * Obtiene el nombre completo de la persona
     */
    @Transient
    public String getNombreCompleto() {
        StringBuilder nombreCompleto = new StringBuilder();
        if (apellidoPat != null) {
            nombreCompleto.append(apellidoPat).append(" ");
        }
        if (apellidoMat != null) {
            nombreCompleto.append(apellidoMat).append(" ");
        }
        nombreCompleto.append(nombres);
        return nombreCompleto.toString().trim();
    }
}

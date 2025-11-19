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
import java.util.HashSet;
import java.util.Set;

/**
 * Entidad Role - Representa roles de usuario en el sistema
 */
@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del rol es obligatorio")
    @Size(max = 255, message = "El nombre del rol no puede exceder 255 caracteres")
    @Column(nullable = false, unique = true)
    private String name;

    @NotBlank(message = "La ruta de inicio es obligatoria")
    @Size(max = 255, message = "La ruta de inicio no puede exceder 255 caracteres")
    @Column(name = "start_path", nullable = false)
    private String startPath;

    @Column(name = "guard_name", nullable = false)
    private String guardName = "web";

    @Column(name = "is_default", nullable = false)
    private Boolean isDefault = false;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "role_has_permissions",
        joinColumns = @JoinColumn(name = "role_id"),
        inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    private Set<Permission> permissions = new HashSet<>();

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

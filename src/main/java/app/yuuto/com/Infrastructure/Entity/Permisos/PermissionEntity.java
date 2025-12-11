package app.yuuto.com.Infrastructure.Entity.Permisos;

import java.util.UUID;

import app.yuuto.com.Domain.Models.Permisos.Permission;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "permisos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PermissionEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 120)
    private String name;

    @Column(length = 255)
    private String description;

     // -----------------------------
    // CONVERSIÓN A DOMINIO
    // -----------------------------
    public Permission toDomain() {
        return Permission.builder()
                .id(this.id)
                .name(this.name)
                .description(this.description)
                .build();
    }

    // -----------------------------
    // CONVERSIÓN DESDE DOMINIO
    // -----------------------------
    public static PermissionEntity fromDomain(Permission permission) {
        return PermissionEntity.builder()
                .id(permission.getId()) // puede ser null si es nuevo
                .name(permission.getName())
                .description(permission.getDescription())
                .build();
    }
}

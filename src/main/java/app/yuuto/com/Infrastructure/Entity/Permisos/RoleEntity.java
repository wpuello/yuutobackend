package app.yuuto.com.Infrastructure.Entity.Permisos;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import app.yuuto.com.Domain.Models.Permisos.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import jakarta.persistence.JoinColumn;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(length = 255)
    private String description;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "rol_permisos",
            joinColumns = @JoinColumn(name = "rol_id"),
            inverseJoinColumns = @JoinColumn(name = "permiso_id")
    )
    private Set<PermissionEntity> permissions;

  
    public Role toDomain() {
        return Role.builder()
                .id(this.id)
                .name(this.name)
                .description(this.description)
                .permissions(
                        this.permissions == null ? Set.of() :
                        this.permissions.stream()
                                .map(PermissionEntity::toDomain)
                                .collect(Collectors.toSet())
                )
                .build();
    }

  
    public static RoleEntity fromDomain(Role role) {
        return RoleEntity.builder()
                .id(role.getId())
                .name(role.getName())
                .description(role.getDescription())
                .permissions(
                        role.getPermissions() == null ? Set.of() :
                        role.getPermissions().stream()
                                .map(PermissionEntity::fromDomain)
                                .collect(Collectors.toSet())
                )
                .build();
    }
}
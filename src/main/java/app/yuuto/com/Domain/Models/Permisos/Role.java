package app.yuuto.com.Domain.Models.Permisos;

import java.util.Set;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    private UUID id;
    private String name;
    private String description;
    private Set<Permission> permissions;

    public Role(String name, String description,Set<Permission> permissions) {
        this.name = name;
        this.description = description;
        this.permissions = permissions;
    }
}

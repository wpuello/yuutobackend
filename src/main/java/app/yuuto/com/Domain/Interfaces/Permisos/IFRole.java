package app.yuuto.com.Domain.Interfaces.Permisos;

import java.util.List;
import java.util.Optional;

import app.yuuto.com.Domain.Models.Permisos.Role;

public interface IFRole {
    Role save(Role role);
    Optional<Role> findByName(String name);
    List<Role> findAll();
}

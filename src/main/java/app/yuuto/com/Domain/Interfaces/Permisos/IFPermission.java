package app.yuuto.com.Domain.Interfaces.Permisos;

import java.util.List;
import java.util.Optional;

import app.yuuto.com.Domain.Models.Permisos.Permission;

public interface IFPermission {
     
    Permission save(Permission permission);
    Optional<Permission> findByName(String name);
    List<Permission> findAll();
}

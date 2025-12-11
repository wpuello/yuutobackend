package app.yuuto.com.Infrastructure.Adapter.Permisos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.yuuto.com.Domain.Interfaces.Permisos.IFPermission;
import app.yuuto.com.Domain.Models.Permisos.Permission;
import app.yuuto.com.Infrastructure.Entity.Permisos.PermissionEntity;
import app.yuuto.com.Infrastructure.Repository.Permisos.PermissionRepository;

@Component
public class PermissionAdapter implements IFPermission {

    @Autowired
    private PermissionRepository repository;

    @Override
    public Permission save(Permission permission) {
        PermissionEntity entity = PermissionEntity.fromDomain(permission);
        PermissionEntity saved = repository.save(entity);
        return saved.toDomain();
    }

    @Override
    public Optional<Permission> findByName(String name) {
        return repository.findByName(name).map(PermissionEntity::toDomain);
    }

    @Override
    public List<Permission> findAll() {
        return repository.findAll()
                .stream()
                .map(PermissionEntity::toDomain)
                .toList();
    }

    
}

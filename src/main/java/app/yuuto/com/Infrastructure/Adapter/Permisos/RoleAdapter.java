package app.yuuto.com.Infrastructure.Adapter.Permisos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.yuuto.com.Domain.Interfaces.Permisos.IFRole;
import app.yuuto.com.Domain.Models.Permisos.Role;
import app.yuuto.com.Infrastructure.Entity.Permisos.RoleEntity;
import app.yuuto.com.Infrastructure.Repository.Permisos.RoleRepository;

@Component
public class RoleAdapter implements IFRole {

    @Autowired
    private RoleRepository repository;

    @Override
    public Role save(Role role) {
        RoleEntity entity = RoleEntity.fromDomain(role);
        RoleEntity saved = repository.save(entity);
        return saved.toDomain();
    }

    @Override
    public Optional<Role> findByName(String name) {
        return repository.findByName(name).map(RoleEntity::toDomain);
    }

    @Override
    public List<Role> findAll() {
        return repository.findAll().stream().map(RoleEntity::toDomain).toList();
    }
    
}

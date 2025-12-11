package app.yuuto.com.Infrastructure.Repository.Permisos;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import app.yuuto.com.Infrastructure.Entity.Permisos.PermissionEntity;

@Repository
public interface PermissionRepository extends JpaRepository<PermissionEntity, UUID> {
    
     Optional<PermissionEntity> findByName(String name);
    
}
    

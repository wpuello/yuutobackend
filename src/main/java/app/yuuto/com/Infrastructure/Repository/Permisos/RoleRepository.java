package app.yuuto.com.Infrastructure.Repository.Permisos;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import app.yuuto.com.Infrastructure.Entity.Permisos.RoleEntity;

public interface RoleRepository extends JpaRepository<RoleEntity, UUID> {
     Optional<RoleEntity> findByName(String name);
}

package app.yuuto.com.Infrastructure.Seeders;

import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import app.yuuto.com.Domain.Interfaces.Permisos.IFPermission;
import app.yuuto.com.Domain.Interfaces.Permisos.IFRole;
import app.yuuto.com.Domain.Models.Permisos.Permission;
import app.yuuto.com.Domain.Models.Permisos.Role;


@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private IFPermission permissionIFRepository;

    @Autowired
    private IFRole roleIFRepository;


    @Override
    public void run(String... args) throws Exception {

        if (!roleIFRepository.findAll().isEmpty()) {
            System.out.println("Seeders ya ejecutados");
            return;
        }

        // Crea permisos usando el puerto
        Permission crearActivo = permissionIFRepository.save(
         new Permission("CREAR_ACTIVO", "Permite crear activos")
        );

        Permission verActivos = permissionIFRepository.save(
         new Permission("VER_ACTIVOS", "Permite ver activos")
        );

        // Crea roles usando el puerto
        Role admin = roleIFRepository.save(
        new Role("ADMIN", "Administrador", Set.of(crearActivo, verActivos))
        );

        Role tecnico = roleIFRepository.save(
        new Role("TECNICO", "Tecnicos", Set.of(crearActivo, verActivos))
        );
       

        System.out.println("Seeders ejecutados con éxito.");
    }
    
}

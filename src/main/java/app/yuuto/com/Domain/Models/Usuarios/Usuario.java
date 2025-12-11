package app.yuuto.com.Domain.Models.Usuarios;

import app.yuuto.com.Domain.Models.Permisos.Permission;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

import app.yuuto.com.Domain.Models.Permisos.*;

public class Usuario {
    
    private UUID id;
    private String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private boolean active;
    private boolean mustChangePassword;
    private Set<Role> roles;
    private Set<Permission> permissions;
    private String assignedLocation;
    private String department;
    private String employeeCode;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}

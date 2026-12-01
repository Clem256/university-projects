package com.devops.spring_boot_jwt.repository;
import com.devops.spring_boot_jwt.classes.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
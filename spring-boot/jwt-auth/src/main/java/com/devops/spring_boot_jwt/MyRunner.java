package com.devops.spring_boot_jwt;

import com.devops.spring_boot_jwt.repository.RoleRepository;
import com.devops.spring_boot_jwt.repository.UserRepository;
import com.devops.spring_boot_jwt.service.CustomUserDetailsService.UserService;
import com.devops.spring_boot_jwt.user.Users;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.devops.spring_boot_jwt.classes.Role;

@Component
public class MyRunner implements CommandLineRunner {
    private static final Logger logger = LoggerFactory.getLogger(MyRunner.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserService userService;

    @Override
    public void run(String... args) throws Exception {
        logger.info("MyRunner is executed");
        Role userRole = new Role();
        userRole.setName("ROLE_USER");
        roleRepository.save(userRole);
        Role adminRole = new Role();
        adminRole.setName("ROLE_ADMIN");
        roleRepository.save(adminRole);
        Users user = new Users();
        user.setUsername("toto");
        user.setPassword("titi");
        user.setEnabled(true);
        userService.createUser(user);

        userService.addRoleToUser("toto", "ROLE_USER");
        Users userAdmin = new Users();
        userAdmin.setUsername("admin");
        userAdmin.setPassword("admin");
        userAdmin.setEnabled(true);
        userService.createUser(userAdmin);
        userService.addRoleToUser("admin", "ROLE_ADMIN");
        userService.addRoleToUser("admin", "ROLE_USER");
    }
}
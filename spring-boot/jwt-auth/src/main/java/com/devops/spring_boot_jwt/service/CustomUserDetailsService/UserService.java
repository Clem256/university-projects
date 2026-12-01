package com.devops.spring_boot_jwt.service.CustomUserDetailsService;


import com.devops.spring_boot_jwt.repository.RoleRepository;
import com.devops.spring_boot_jwt.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.devops.spring_boot_jwt.classes.Role;
import com.devops.spring_boot_jwt.user.Users;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;
    public Users createUser(Users user) {
        return userRepository.save(user);
    }
    public void addRoleToUser(String username, String roleName) {
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Role role = roleRepository.findByName(roleName)
        .orElseThrow(() -> new RuntimeException("Role not found"));
        user.getRoles().add(role);
        userRepository.save(user);
    }
}

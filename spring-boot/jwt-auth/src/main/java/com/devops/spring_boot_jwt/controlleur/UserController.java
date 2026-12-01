package com.devops.spring_boot_jwt.controlleur;

import com.devops.spring_boot_jwt.repository.UserRepository;
import com.devops.spring_boot_jwt.service.CustomUserDetailsService.UserService;
import com.devops.spring_boot_jwt.user.Users;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.IteratorUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Iterator;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/admin")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<Users>> getUsers(){
        Iterable<Users> users = userRepository.findAll();
        return new ResponseEntity<List<Users>>(IteratorUtils.toList(users.iterator()), HttpStatus.OK);    }
}

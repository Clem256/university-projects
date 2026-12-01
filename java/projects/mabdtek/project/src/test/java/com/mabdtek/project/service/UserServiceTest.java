package com.mabdtek.project.service;

import com.mabdtek.entity.User;
import com.mabdtek.repository.UserRepository;
import com.mabdtek.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldReturnAllUsers() {
        User user = new User();
        user.setId(1);

        when(userRepository.findAll()).thenReturn(List.of(user));

        List<User> users = userService.getAll();

        assertEquals(1, users.size());
        verify(userRepository).findAll();
    }

    @Test
    void shouldGetUserById() {
        User u = new User();
        u.setId(1);

        when(userRepository.findById(1)).thenReturn(Optional.of(u));

        Optional<User> result = userService.getById(1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
    }

    @Test
    void shouldCreateUser() {
        User user = new User();
        user.setPassword("password");
        when(userRepository.save(user)).thenReturn(user);
        when(passwordEncoder.encode(any())).thenReturn("encodedPassword");

        User createdUser = userService.create(user);

        assertNotNull(createdUser);
        verify(userRepository).save(user);
    }

    @Test
    void shouldUpdateUser() {
        User existingUser = new User();
        existingUser.setId(1);

        User updatedUser = new User();
        updatedUser.setUsername("new");

        when(userRepository.findById(1)).thenReturn(Optional.of(existingUser));
        when(userRepository.save(existingUser)).thenReturn(existingUser);

        Optional<User> result = userService.update(1, updatedUser);

        assertTrue(result.isPresent());
        assertEquals("new", existingUser.getUsername());
        verify(userRepository).findById(1);
        verify(userRepository).save(existingUser);
    }

    @Test
    void shouldDeleteUser() {
        userService.delete(1);
        verify(userRepository).deleteById(1);
    }
}

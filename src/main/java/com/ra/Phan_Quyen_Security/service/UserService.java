package com.ra.Phan_Quyen_Security.service;

import com.ra.Phan_Quyen_Security.model.Role;
import com.ra.Phan_Quyen_Security.model.User;
import com.ra.Phan_Quyen_Security.model.dto.RegisterRequest;
import com.ra.Phan_Quyen_Security.repo.RoleRepository;
import com.ra.Phan_Quyen_Security.repo.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUserName())) {
            throw new RuntimeException("Username already exists!");
        }
        User user = new User();
        user.setUserName(request.getUserName());
        user.setPassWord(passwordEncoder.encode(request.getPassword()));

        Role roleUser = roleRepository.findByRoleName("USER")
                .orElseGet(() -> roleRepository.save(new Role(null, "USER")));

        user.setRoles(new HashSet<>());
        user.getRoles().add(roleUser);

        return userRepository.save(user);
    }
}
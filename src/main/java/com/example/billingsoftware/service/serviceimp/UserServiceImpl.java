package com.example.billingsoftware.service.serviceimp;

import com.example.billingsoftware.entity.Users;
import com.example.billingsoftware.io.UserRequest;
import com.example.billingsoftware.io.UserResponse;
import com.example.billingsoftware.repository.UserRepository;
import com.example.billingsoftware.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public UserResponse createUser(UserRequest request) {
        Users newUsers =  convertToEntity(request);

        userRepository.save(newUsers);
        return convertToResponse(newUsers);
    }

    private UserResponse convertToResponse(Users newUsers) {
        return UserResponse.builder()
                .name(newUsers.getName())
                .email(newUsers.getEmail())
                .userId(newUsers.getUserId())
                .role(newUsers.getRole())
                .createdAt(newUsers.getCreatedAt())
                .updatedAt(newUsers.getUpdatedAt())
                .build();
    }

    private Users convertToEntity(UserRequest request) {
         return Users.builder()
                 .userId(UUID.randomUUID().toString())
                 .email(request.getEmail())
                 .password(passwordEncoder.encode(request.getPassword()))
                 .role(request.getRole().toUpperCase())
                 .name(request.getName())
                 .build();
    }

    @Override
    public String getUserRole(String email) {
        Users existingUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        return existingUser.getRole();
    }

    @Override
    public List<UserResponse> readUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(String id) {
        Users existingUser = userRepository.findByUserId(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        userRepository.delete(existingUser);
    }
}

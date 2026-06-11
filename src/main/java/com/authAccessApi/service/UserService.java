package com.authAccessApi.service;

import com.authAccessApi.enums.Role;
import com.authAccessApi.exception.ResourceNotFoundException;
import com.authAccessApi.mapper.UserMapper;
import com.authAccessApi.dto.UserResponse;
import com.authAccessApi.dto.UserRequest;
import com.authAccessApi.entity.User;
import com.authAccessApi.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserResponse createInitialAdmin(UserRequest dto) {
        if (userRepo.count() > 0) {
            throw new IllegalStateException("Admin already created");
        }

        User user = userMapper.toEntity(dto);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.ADMIN); // Force role to ADMIN

        return userMapper.toDto(userRepo.save(user));
    }


    public UserResponse create(UserRequest request){
        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userMapper.toDto(userRepo.save(user));
    }

    public UserResponse getById(Long id){
        User user = userRepo.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("User not found with id:"+id));
        return userMapper.toDto(user);
    }

    public List<UserResponse> getAllUsers(){
        return userRepo.findAll()
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    public UserResponse updateUser(Long id,UserRequest request){
        User user = userRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User not found with id:"+id));
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        return userMapper.toDto(userRepo.save(user));
    }

    public void deleteUser(Long id){
        User user = userRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User not found with id:"+id));
        userRepo.delete(user);
    }
}

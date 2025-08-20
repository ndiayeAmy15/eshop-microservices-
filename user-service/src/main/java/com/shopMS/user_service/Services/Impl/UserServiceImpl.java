package com.shopMS.user_service.Services.Impl;

import com.shopMS.user_service.DTO.UserDTO;
import com.shopMS.user_service.Entities.Users;
import com.shopMS.user_service.Repository.UserRepository;
import com.shopMS.user_service.Services.UserService;
import com.shopMS.user_service.mapper.UserMapping;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapping userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapping userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toUserDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO getUserById(Long id) {
        Users user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé avec id " + id));
        return userMapper.toUserDto(user);
    }

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        Users user = userMapper.fromUserDto(userDTO);
        Users savedUser = userRepository.save(user);
        return userMapper.toUserDto(savedUser);
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO userDTO) {
        Users existingUser = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé avec id " + id));

        existingUser.setNom(userDTO.getNom());
        existingUser.setEmail(userDTO.getEmail());
        existingUser.setMotDePasse(userDTO.getMotDePasse());
        existingUser.setOrderId(userDTO.getOrderId());

        Users updatedUser = userRepository.save(existingUser);
        return userMapper.toUserDto(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new EntityNotFoundException("Utilisateur non trouvé avec id " + id);
        }
        userRepository.deleteById(id);
    }
}

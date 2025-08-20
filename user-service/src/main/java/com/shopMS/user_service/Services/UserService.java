package com.shopMS.user_service.Services;

import com.shopMS.user_service.DTO.UserDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    List<UserDTO> getAllUsers();
    UserDTO getUserById(Long id);
    UserDTO createUser(UserDTO UserDTO);
    UserDTO updateUser(Long id, UserDTO UserDTO);
    void deleteUser(Long id);
}

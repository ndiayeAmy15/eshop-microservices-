package com.shopMS.user_service.mapper;


import com.shopMS.user_service.DTO.UserDTO;
import com.shopMS.user_service.Entities.Users;
import org.mapstruct.Mapper;
@Mapper(componentModel = "spring")
public interface UserMapping {
    UserDTO toUserDto(Users user);
    Users fromUserDto(UserDTO userDTO);
}

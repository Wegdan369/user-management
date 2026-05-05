package com.MVC.user_management.User.Mapper;

import com.MVC.user_management.User.Dtos.UserRequestDto;
import com.MVC.user_management.User.Dtos.UserResponseDto;
import com.MVC.user_management.User.Entity.Role;
import com.MVC.user_management.User.Entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserRequestDto dto);
    UserResponseDto toDto(User user);
    default void setDefaultRole(UserRequestDto dto,@MappingTarget User user){
        if(user.getRole()==null){
            user.setRole(Role.CUSTOMER);
        }
    }
}

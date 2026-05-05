package com.MVC.user_management.User.Service;

import com.MVC.user_management.User.Dtos.UserRequestDto;
import com.MVC.user_management.User.Dtos.UserResponseDto;
import com.MVC.user_management.User.Entity.User;
import com.MVC.user_management.User.Mapper.UserMapper;
import com.MVC.user_management.User.Rpos.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private UserMapper userMapper;
    public UserResponseDto create(UserRequestDto dto){
        User user=userMapper.toEntity(dto);
        return userMapper.toDto(userRepo.save(user));
    }
    public List<UserResponseDto> getAllUser(){
        return userRepo.findAll()
                .stream()
                .map(userMapper::toDto)
                .toList();
    }
    public UserResponseDto getById(Long id){
        User user=userRepo.findById(id)
                .orElseThrow(()-> new RuntimeException("User not found"));
        return userMapper.toDto(user);
    }

    public void delete(Long id){
        userRepo.deleteById(id);
    }
}

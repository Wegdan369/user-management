package com.MVC.user_management.User.Controller;

import com.MVC.user_management.User.Dtos.UserRequestDto;
import com.MVC.user_management.User.Dtos.UserResponseDto;
import com.MVC.user_management.User.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAll(){
        return  ResponseEntity.ok(userService.getAllUser());
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getById(@PathVariable Long id){
        return ResponseEntity.ok(userService.getById(id));
    }
    @PostMapping
    public ResponseEntity<UserResponseDto> create(@RequestBody UserRequestDto dto){
        return ResponseEntity.status(201).body(userService.create(dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable(name = "id") Long id)
    {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

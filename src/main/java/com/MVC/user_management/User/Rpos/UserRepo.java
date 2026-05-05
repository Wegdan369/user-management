package com.MVC.user_management.User.Rpos;

import com.MVC.user_management.User.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Long> {
    Optional<User>findByEmail(String email);
}

package com.demo.student.blog.Repository;

import com.demo.student.blog.Entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    boolean existsByEmail(@Email @NotBlank String email);

    Optional<User> findByEmail(String username);
}

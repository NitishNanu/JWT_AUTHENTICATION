package com.nitish.jwt_auth.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.nitish.jwt_auth.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

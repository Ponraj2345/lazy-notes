package com.ponraj.lazy_notes.repository;

import com.ponraj.lazy_notes.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
    @Query("SELECT u.userId FROM User u WHERE u.username = :username")
    Long findUserIdByUsername(@Param("username") String username);
}

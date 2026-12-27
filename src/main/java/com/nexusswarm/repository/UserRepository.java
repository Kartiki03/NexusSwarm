package com.nexusswarm.repository;

import com.nexusswarm.entity.Role;
import com.nexusswarm.entity.User;
import com.nexusswarm.entity.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    List<User> findByRole(Role role);

    List<User> findByStatus(UserStatus status);

    long countByStatus(UserStatus status);

    List<User> findAllByOrderByCreatedAtDesc();
}

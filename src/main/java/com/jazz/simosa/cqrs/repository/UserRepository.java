package com.jazz.simosa.cqrs.repository;

import com.jazz.simosa.cqrs.model.TblUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<TblUser, Long> {
    Optional<TblUser> findByEmail(String email);
    Optional<TblUser> findByUsername(String username);
}
package dev.java10x.PersonaAPI.repository;

import dev.java10x.PersonaAPI.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

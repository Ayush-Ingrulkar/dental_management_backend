package com.example.dental_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.dental_management.entity.AppUser;

@Repository
public interface UserRepository extends JpaRepository<AppUser, Integer> {
	Optional<AppUser> findByEmail(String email);
	boolean existsByEmail(String email);
}

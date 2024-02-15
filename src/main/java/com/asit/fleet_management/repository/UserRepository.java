package com.asit.fleet_management.repository;

import com.asit.fleet_management.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
	Optional<User> findByEmail(String username);

	Optional<User> deleteByEmail(String email);

	Optional<User> findByEmailAndPassword(String username,String password);
}

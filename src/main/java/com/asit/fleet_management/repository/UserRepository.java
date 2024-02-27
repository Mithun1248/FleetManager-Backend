package com.asit.fleet_management.repository;

import com.asit.fleet_management.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
	Optional<User> findByEmail(String username);

	Integer deleteByEmail(String email);

	Optional<User> findByEmailAndPassword(String username,String password);

//	@Query("SELECT u FROM User u LEFT JOIN FETCH u.userDetail")
	@Query(value = "SELECT u.email FROM User u LIMIT 1", nativeQuery = true)
	String findAllWithUserDetail();
}

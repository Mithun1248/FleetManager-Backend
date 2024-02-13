package com.asit.fleet_management.repository;

import com.asit.fleet_management.model.UserDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDetailRepo extends JpaRepository<UserDetail,Integer> {
    @Query("SELECT u FROM UserDetail u WHERE u.user.email = :email")
    public Optional<UserDetail> findByUser(String email);
}

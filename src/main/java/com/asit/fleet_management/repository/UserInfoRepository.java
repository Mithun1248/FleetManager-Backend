package com.asit.fleet_management.repository;

import com.asit.fleet_management.model.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserInfoRepository extends JpaRepository<UserInfo,Integer> {
	Optional<UserInfo> findByName(String username);
}

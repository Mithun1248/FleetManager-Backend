package com.asit.fleet_management.controller;

import com.asit.fleet_management.dto.AuthRequest;
import com.asit.fleet_management.model.UserInfo;
import com.asit.fleet_management.repository.UserInfoRepository;
import com.asit.fleet_management.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityTesting {
	@Autowired
	private JwtService jwtService;
	@Autowired
	private AuthenticationManager authenticationManager;

	@GetMapping("/")
	public String greet(){
		return "Greetings";
	}

	@GetMapping("/admin")
	@PreAuthorize("hasAuthority('ROLE_ADMIN')")
	public String greets(){
		return "Greetings for admin";
	}

	@PostMapping("/authenticate")
	public String authenticateAndGetToken(@RequestBody AuthRequest authRequest){
		Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
		if(authentication.isAuthenticated()){
			return jwtService.generateToken(authRequest.getUsername());
		} else {
			throw new UsernameNotFoundException("invalid user request !");
		}
	}

	@Autowired
	UserInfoRepository userInfoRepository;
	@Autowired
	PasswordEncoder passwordEncoder;

//	@EventListener(ApplicationReadyEvent.class)
	public void addUser(){
		UserInfo userInfo = new UserInfo();
		userInfo.setName("asit");
		userInfo.setPassword(passwordEncoder.encode("asit"));
		userInfo.setRoles("ROLE_ADMIN");
		userInfoRepository.save(userInfo);
	}
}

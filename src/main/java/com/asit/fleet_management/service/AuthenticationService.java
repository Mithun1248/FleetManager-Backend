package com.asit.fleet_management.service;

import com.asit.fleet_management.dto.*;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.model.User;
import com.asit.fleet_management.model.UserDetail;
import com.asit.fleet_management.repository.UserRepository;
import com.asit.fleet_management.security.JwtService;
import com.asit.fleet_management.security.Role;
import com.asit.fleet_management.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;

	public SignUpResponse signUp(SignUpRequest request) {
		User user = new User();
		user.setEmail(request.getEmail());
		user.setFirstName(request.getFirstName());
		user.setLastName(request.getLastName());
		user.setRoles(List.of(Role.USER));
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		User savedUser = null;
		try {
			savedUser = userRepository.save(user);
		}
		catch (DataIntegrityViolationException ex){
			if(ex.getMessage().contains("Duplicate"))
				throw new AuthenticationException(HttpStatus.CONFLICT,"Duplicate email "+user.getEmail());
		}
		return SignUpResponse.builder().email(savedUser.getEmail())
				.name(savedUser.getFirstName()).build();
	}

	public JwtAuthenticationResponse signIn(SignInRequest request) {
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
		var user = userRepository.findByEmail(request.getEmail())
				.orElseThrow(() -> new AuthenticationException(HttpStatus.UNAUTHORIZED,"Invalid email or password"));
		var jwt = jwtService.generateToken(user);
		var refreshToken = jwtService.generateRefreshToken(new HashMap<>(), user);
		JwtAuthenticationResponse jwtAuthenticationResponse = new JwtAuthenticationResponse();
		jwtAuthenticationResponse.setToken(jwt);
		jwtAuthenticationResponse.setRefreshToken(refreshToken);
		AuthUtil.addUser(user.getEmail());
		return jwtAuthenticationResponse;
	}

	public JwtAuthenticationResponse refreshToken(RefreshTokenRequest request) {
		String userEmail = jwtService.extractUsername(request.getToken());
		User user = userRepository.findByEmail(userEmail).orElseThrow();
		if (Boolean.TRUE.equals(jwtService.validateToken(request.getToken(), user))) {
			var jwt = jwtService.generateToken(user);
			JwtAuthenticationResponse jwtAuthenticationResponse = new JwtAuthenticationResponse();
			jwtAuthenticationResponse.setToken(jwt);
			jwtAuthenticationResponse.setRefreshToken(request.getToken());
			return jwtAuthenticationResponse;
		}
		return null;
	}
}

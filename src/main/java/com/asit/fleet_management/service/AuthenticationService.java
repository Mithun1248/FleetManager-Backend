package com.asit.fleet_management.service;

import com.asit.fleet_management.dto.*;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.model.User;
import com.asit.fleet_management.model.UserDetail;
import com.asit.fleet_management.repository.UserDetailRepo;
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
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	private final UserDetailRepo userDetailRepo;

	public SignUpResponse signUp(SignUpRequest request) {
		User user = new User();
		user.setEmail(request.getEmail());
		user.setFirstName(request.getFirstName());
		user.setLastName(request.getLastName());
		user.setRoles(Set.of(Role.USER));
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		UserDetail savedUser = null;
		try {
			UserDetail userDetail = new UserDetail();
			userRepository.save(user);
			userDetail.setUser(user);

			savedUser = userDetailRepo.save(userDetail);
		}
		catch (DataIntegrityViolationException ex){
			if(ex.getMessage().contains("Duplicate"))
				throw new AuthenticationException(HttpStatus.CONFLICT,"Duplicate email "+user.getEmail());
		}
		return SignUpResponse.builder().email(savedUser.getUser().getEmail())
				.name(savedUser.getUser().getFirstName()).build();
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

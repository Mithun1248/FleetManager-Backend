package com.asit.fleet_management;

import com.asit.fleet_management.security.Role;
import com.asit.fleet_management.model.User;
import com.asit.fleet_management.repository.UserRepository;
import com.asit.fleet_management.util.AuthUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@EnableScheduling
public class FleetManagementApplication implements CommandLineRunner {

	@Autowired
	private UserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(FleetManagementApplication.class, args);
	}

	@Scheduled(fixedRate = 1000)
	public void removeOldElements(){
		long currentTime = System.currentTimeMillis();
		AuthUtil.getUserOtp().entrySet()
				.removeIf(entry -> currentTime-entry.getValue().issuedTime >60000);
	}

	@Override
	public void run(String... args) throws Exception {
		List<User> users = userRepository.findAll();
		if(users.isEmpty()) {
			User admin = new User();
			admin.setFirstName("admin");
			admin.setLastName("admin");
			admin.setEmail("admin@gmail.com");
			admin.setRoles(List.of(Role.ADMIN));
			admin.setPassword(new BCryptPasswordEncoder().encode("admin"));
			userRepository.save(admin);
		}
	}
}

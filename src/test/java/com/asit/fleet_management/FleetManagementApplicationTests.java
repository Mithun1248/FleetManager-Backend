package com.asit.fleet_management;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FleetManagementApplicationTests {

	@Test
	void contextLoads() {
		Assertions.assertTrue(true);
	}

	@Test
	void applicationStart(){
		FleetManagementApplication.main(new String[]{});
	}

}

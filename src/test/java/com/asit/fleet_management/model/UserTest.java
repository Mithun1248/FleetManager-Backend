package com.asit.fleet_management.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UserTest {

    private User user;

    @BeforeEach
    public void setup(){
        user = new User();
    }

    @Test
    void isAccountNonExpired(){
        Assertions.assertTrue(user.isAccountNonExpired());
    }

    @Test
    void isAccountNonLocked(){
        Assertions.assertTrue(user.isAccountNonLocked());
    }

    @Test
    void isCredentialsNonExpired(){
        Assertions.assertTrue(user.isCredentialsNonExpired());
    }

    @Test
    void isEnabled(){
        Assertions.assertTrue(user.isEnabled());
    }
}

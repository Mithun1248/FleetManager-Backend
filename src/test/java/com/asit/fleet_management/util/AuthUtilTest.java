package com.asit.fleet_management.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AuthUtilTest {

    @Test
    void addUser(){
        AuthUtil.addUser("test@gmail.com");
        Assertions.assertTrue(AuthUtil.checkUser("test@gmail.com"));
    }

    @Test
    void removeUser(){
        AuthUtil.addUser("test@gmail.com");
        Assertions.assertTrue(AuthUtil.removeUser("test@gmail.com"));
    }

    @Test
    void addUserOtp(){
        AuthUtil.addUserOtp("test@gmail.com");
        Assertions.assertTrue(AuthUtil.checkUserOtp("test@gmail.com"));
    }

    @Test
    void getUserOtp(){
        AuthUtil.addUserOtp("test@gmail.com");
        Assertions.assertNotNull(AuthUtil.getUserOtp("test@gmail.com"));
    }
}

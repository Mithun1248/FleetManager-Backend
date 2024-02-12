package com.asit.fleet_management.util;

import lombok.experimental.UtilityClass;

import java.util.HashSet;
import java.util.Set;

@UtilityClass
public class AuthUtil {

    private static volatile Set<String> userLogStatus = new HashSet<>();

    public boolean checkUser(String email){
        return userLogStatus.contains(email);
    }

    public boolean addUser(String email){
        return userLogStatus.add(email);
    }

    public static boolean removeUser(String email){
        return userLogStatus.remove(email);
    }
}

package com.asit.fleet_management.util;

import lombok.AllArgsConstructor;
import lombok.experimental.UtilityClass;

import java.util.*;

@UtilityClass
public class AuthUtil {

    @AllArgsConstructor
    public class Otp{
        public Long issuedTime;
        public Integer otp;
    }

    private static Set<String> userLogStatus = new HashSet<>();

    private static Map<String,Otp> userOtp = new HashMap<>();

    private Random random = new Random();

    public boolean checkUser(String email){
        return userLogStatus.contains(email);
    }

    public boolean addUser(String email){
        return userLogStatus.add(email);
    }

    public static boolean removeUser(String email){
        return userLogStatus.remove(email);
    }

    public boolean checkUserOtp(String email){
        return userOtp.containsKey(email);
    }

    public Integer addUserOtp(String email){
        userOtp.put(email,
                new Otp(System.currentTimeMillis(),random.nextInt(100000,999999)));
        return userOtp.get(email).otp;
    }

    public static Integer getUserOtp(String email){
        return userOtp.get(email).otp;
    }

    public static Map<String,Otp> getUserOtp(){
        return userOtp;
    }



}

package com.asit.fleet_management.util;

import com.asit.fleet_management.security.EnumConvertor;
import com.asit.fleet_management.security.Role;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Set;

class EnumConvertorTest {

    private final EnumConvertor enumConverter = new EnumConvertor();

    @Test
    void convertToDatabaseColumn(){
        String result = enumConverter.convertToDatabaseColumn(Set.of(Role.USER,Role.ADMIN));
        Assertions.assertTrue(result.contains("ADMIN"));
        Assertions.assertTrue(result.contains("USER"));
    }

    @Test
    void convertToEntityAttribute(){
        Set<Role> result = enumConverter.convertToEntityAttribute("ADMIN,USER");
        Assertions.assertEquals(result,Set.of(Role.USER,Role.ADMIN));
    }
}

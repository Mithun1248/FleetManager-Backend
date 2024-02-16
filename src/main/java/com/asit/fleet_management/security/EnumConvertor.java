package com.asit.fleet_management.security;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Converter
public class EnumConvertor implements AttributeConverter<Set<Role>,String> {
    @Override
    public String convertToDatabaseColumn(Set<Role> attribute) {
        return attribute.stream()
                .map(Enum::name)
                .collect(Collectors.joining(","));
    }

    @Override
    public Set<Role> convertToEntityAttribute(String dbData) {
        return Arrays.stream(dbData.split(","))
                .map(Role::valueOf).collect(Collectors.toSet());
    }
}

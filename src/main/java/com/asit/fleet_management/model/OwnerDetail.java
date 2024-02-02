package com.asit.fleet_management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity
public class OwnerDetail {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	UUID id;
	String name;
	String address;
	int age;
}

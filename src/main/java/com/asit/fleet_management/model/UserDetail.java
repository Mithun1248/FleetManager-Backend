package com.asit.fleet_management.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class UserDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String gender;
    private Integer age;

    private String address;

    @Column(unique = true)
    private String contact;

    @Column(columnDefinition = "Longblob")
    private byte[] profileImage;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}

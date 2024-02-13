package com.asit.fleet_management.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class UserDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String address;

    @Column(unique = true)
    private String phNo;

    @Column(columnDefinition = "Longblob")
    private byte[] profileImage;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    private User user;
}

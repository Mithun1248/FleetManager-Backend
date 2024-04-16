package com.asit.fleet_management.view;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

@Entity
@Immutable
@Getter
public class TripView {

    @Id
    private Integer id;

    private String source;

    private String destination;

}

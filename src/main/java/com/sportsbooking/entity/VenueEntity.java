package com.sportsbooking.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "venues")
public class VenueEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    private String sportCode;


}

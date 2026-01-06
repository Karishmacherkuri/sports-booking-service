package com.sportsbooking.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "slots",
       uniqueConstraints = @UniqueConstraint(
           columnNames = {"venue_id", "startTime", "endTime"}))
@Data
public class SlotEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @ManyToOne
    @JoinColumn(name = "venue_id")
    private VenueEntity venue;

    private boolean booked;


}

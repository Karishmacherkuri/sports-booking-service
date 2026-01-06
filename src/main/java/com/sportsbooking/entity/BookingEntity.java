package com.sportsbooking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "bookings")
@Data
public class BookingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userName;
    private String status; // BOOKED / CANCELLED

    @OneToOne
    @JoinColumn(name = "slot_id", unique = true)
    private SlotEntity slot;


}

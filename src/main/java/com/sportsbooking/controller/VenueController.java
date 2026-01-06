package com.sportsbooking.controller;

import com.sportsbooking.entity.VenueEntity;
import com.sportsbooking.service.VenueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/venues")
public class VenueController {

    @Autowired
    private VenueService venueService;

    @PostMapping
    public VenueEntity create(@RequestBody VenueEntity venue) {
        return venueService.createVenue(venue);
    }

    @GetMapping
    public List<VenueEntity> list() {
        return venueService.getAllVenues();
    }
}

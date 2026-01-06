package com.sportsbooking.controller;

import com.sportsbooking.entity.SlotEntity;
import com.sportsbooking.service.SlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/venues/{venueId}/slots")
public class SlotController {

    @Autowired
    private SlotService slotService;

    @PostMapping
    public SlotEntity addSlot(@PathVariable Long venueId,
                              @RequestBody SlotEntity slot) {
        return slotService.addSlot(venueId, slot);
    }
}

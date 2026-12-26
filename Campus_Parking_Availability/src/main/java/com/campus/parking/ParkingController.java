package com.campus.parking;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/parking/zones")
public class ParkingController {
    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @GetMapping("/{zoneId}/availability")
    public ResponseEntity<ZoneAvailability> availability(@PathVariable("zoneId") long zoneId) {
        if (zoneId <= 0) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.of(parkingService.availability(zoneId));
    }
}

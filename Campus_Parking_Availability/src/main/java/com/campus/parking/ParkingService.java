package com.campus.parking;

import java.util.Optional;

public interface ParkingService {
    Optional<ZoneAvailability> availability(long zoneId);
}

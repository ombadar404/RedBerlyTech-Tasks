package com.campus.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class ParkingSlotsTest {
    @Test
    void handlesDuplicatesWithoutModifyingOccupied() {
        List<Integer> occupied = new ArrayList<>(List.of(1, 3, 3, 5));

        assertEquals(List.of(2, 4, 6), ParkingSlots.freeSpots(6, occupied));
        assertEquals(List.of(1, 3, 3, 5), occupied);
    }

    @Test
    void fullZoneHasNoFreeSpots() {
        assertEquals(List.of(), ParkingSlots.freeSpots(3, List.of(1, 2, 3)));
    }

    @Test
    void emptyCapacityHasNoFreeSpots() {
        assertEquals(List.of(), ParkingSlots.freeSpots(0, List.of()));
    }

    @Test
    void returnsAllSpotsInAscendingOrderWhenNoneOccupied() {
        assertEquals(List.of(1, 2, 3), ParkingSlots.freeSpots(3, List.of()));
    }

    @Test
    void supportsMaximumCapacity() {
        List<Integer> free = ParkingSlots.freeSpots(100_000, List.of(100_000));
        assertEquals(99_999, free.size());
        assertEquals(99_999, free.get(free.size() - 1));
    }

    @Test
    void rejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> ParkingSlots.freeSpots(-1, List.of()));
        assertThrows(IllegalArgumentException.class, () -> ParkingSlots.freeSpots(100_001, List.of()));
        assertThrows(IllegalArgumentException.class, () -> ParkingSlots.freeSpots(2, List.of(0)));
        assertThrows(IllegalArgumentException.class, () -> ParkingSlots.freeSpots(2, List.of(3)));
    }
}

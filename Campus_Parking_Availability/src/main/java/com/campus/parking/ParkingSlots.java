package com.campus.parking;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class ParkingSlots {
    private ParkingSlots() {
    }

    public static List<Integer> freeSpots(int capacity, List<Integer> occupied) {
        if (capacity < 0 || capacity > 100_000) {
            throw new IllegalArgumentException("capacity must be between 0 and 100000");
        }
        Objects.requireNonNull(occupied, "occupied must not be null");
        boolean[] taken = new boolean[capacity + 1];
        for (Integer slot : occupied) {
            if (slot == null || slot < 1 || slot > capacity) {
                throw new IllegalArgumentException("occupied slot must be between 1 and capacity");
            }
            taken[slot] = true;
        }

        List<Integer> free = new ArrayList<>();
        for (int slot = 1; slot <= capacity; slot++) {
            if (!taken[slot]) {
                free.add(slot);
            }
        }
        return free;
    }
}

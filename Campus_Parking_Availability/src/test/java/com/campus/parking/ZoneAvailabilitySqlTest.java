package com.campus.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import org.junit.jupiter.api.Test;

class ZoneAvailabilitySqlTest {
    @Test
    void includesEmptyFullAndPartiallyOccupiedZonesInIdOrder() throws Exception {
        try (Connection connection = DriverManager.getConnection("jdbc:h2:mem:parking");
             Statement statement = connection.createStatement()) {
            statement.execute("CREATE TABLE parking_zones (id BIGINT PRIMARY KEY, name VARCHAR(100))");
            statement.execute("CREATE TABLE parking_spots (id BIGINT PRIMARY KEY, zone_id BIGINT "
                    + "REFERENCES parking_zones(id), occupied BOOLEAN NOT NULL)");
            statement.execute("INSERT INTO parking_zones VALUES (3, 'Empty'), (1, 'Full'), (2, 'Partial')");
            statement.execute("INSERT INTO parking_spots VALUES "
                    + "(1, 1, TRUE), (2, 1, TRUE), (3, 2, FALSE), (4, 2, TRUE)");
            String sql;
            try (var resource = getClass().getResourceAsStream("/zone-availability.sql")) {
                assertTrue(resource != null, "SQL resource must exist");
                sql = new String(resource.readAllBytes(), StandardCharsets.UTF_8);
            }
            try (ResultSet results = statement.executeQuery(sql)) {
                assertTrue(results.next());
                assertZone(results, 1, "Full", 2, 0);
                assertTrue(results.next());
                assertZone(results, 2, "Partial", 2, 1);
                assertTrue(results.next());
                assertZone(results, 3, "Empty", 0, 0);
                assertFalse(results.next());
            }
        }
    }

    private static void assertZone(ResultSet results, long id, String name, long total, long free)
            throws Exception {
        assertEquals(id, results.getLong("zone_id"));
        assertEquals(name, results.getString("name"));
        assertEquals(total, results.getLong("total_spaces"));
        assertEquals(free, results.getLong("free_spaces"));
    }
}

# Campus Parking Availability

Java 17 and Maven are required. Run the tests with `mvn test`.

## Free slots

`ParkingSlots.freeSpots(capacity, occupied)` returns the available slot numbers
from 1 through `capacity`, in ascending order. Duplicate observations are
counted once and the input list is not modified. Capacity must be between 0
and 100,000, and occupied slots must be non-null and within the valid range.
The method uses O(capacity + occupied observations) time and O(capacity) space.

## Availability API

`GET /parking/zones/{zoneId}/availability` returns:

- `200 OK` with a JSON record such as `{"zoneId":7,"total":10,"free":4}` when the zone exists.
- `404 Not Found` when the service returns an empty result.
- `400 Bad Request` when the ID is malformed, out of the `long` range, or not positive.

The controller uses the `ParkingService` interface through constructor injection.
This project intentionally supplies no service or database implementation. To
start the application, provide a Spring bean implementing `ParkingService`;
the web tests supply a mock instead.

## SQL

The query in `src/main/resources/zone-availability.sql` reports each zone's ID,
name, total spaces, and free spaces, including zones without spots. It uses a
left join and counts spot IDs rather than joined rows to give empty zones zero
total spaces.

An index such as `CREATE INDEX idx_parking_spots_zone_occupied ON parking_spots
(zone_id, occupied);` can speed up finding a zone's spots for the join and
provides the occupancy value in the index. Its actual benefit depends on the
database, data distribution, and query plan.

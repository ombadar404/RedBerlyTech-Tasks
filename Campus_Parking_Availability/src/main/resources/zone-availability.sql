SELECT z.id AS zone_id,
       z.name,
       COUNT(s.id) AS total_spaces,
       COUNT(CASE WHEN s.occupied = FALSE THEN 1 END) AS free_spaces
FROM parking_zones z
LEFT JOIN parking_spots s ON s.zone_id = z.id
GROUP BY z.id, z.name
ORDER BY z.id;

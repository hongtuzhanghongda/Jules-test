package com.example.jules.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class GisUtilTest {

    @Test
    void testCalculateDistance() {
        // Paris to New York
        double lat1 = 48.8566;
        double lon1 = 2.3522;
        double lat2 = 40.7128;
        double lon2 = -74.0060;
        double distance = GisUtil.calculateDistance(lon1, lat1, lon2, lat2);
        assertEquals(5837000, distance, 1000); // approximately 5837 km
    }

    @Test
    void testIsIntersection() {
        // A square in San Francisco
        List<GisUtil.Point> region1 = List.of(
                new GisUtil.Point(-122.4194, 37.7749),
                new GisUtil.Point(-122.4194, 37.7750),
                new GisUtil.Point(-122.4193, 37.7750),
                new GisUtil.Point(-122.4193, 37.7749)
        );

        // A square that intersects with the first one
        List<GisUtil.Point> region2 = List.of(
                new GisUtil.Point(-122.41935, 37.77495),
                new GisUtil.Point(-122.41935, 37.77505),
                new GisUtil.Point(-122.41925, 37.77505),
                new GisUtil.Point(-122.41925, 37.77495)
        );

        // A square that does not intersect with the first one
        List<GisUtil.Point> region3 = List.of(
                new GisUtil.Point(-122.4200, 37.7755),
                new GisUtil.Point(-122.4200, 37.7756),
                new GisUtil.Point(-122.4199, 37.7756),
                new GisUtil.Point(-122.4199, 37.7755)
        );

        assertTrue(GisUtil.isIntersection(region1, region2));
        assertFalse(GisUtil.isIntersection(region1, region3));
    }
}
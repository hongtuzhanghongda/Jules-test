package com.example.jules.util;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GisUtil {

    private static final double EARTH_RADIUS = 6371000; // a verage radius of the earth in meters
    private static final GeometryFactory GEOMETRY_FACTORY = new GeometryFactory();

    /**
     * Calculates the distance between two points in meters.
     *
     * @param lon1 Longitude of the first point
     * @param lat1 Latitude of the first point
     * @param lon2 Longitude of the second point
     * @param lat2 Latitude of the second point
     * @return The distance between the two points in meters
     */
    public static double calculateDistance(double lon1, double lat1, double lon2, double lat2) {
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS * c;
    }

    /**
     * Checks if two closed regions intersect.
     *
     * @param region1 A list of points representing the first closed region
     * @param region2 A list of points representing the second closed region
     * @return True if the regions intersect, false otherwise
     */
    public static boolean isIntersection(List<Point> region1, List<Point> region2) {
        Polygon polygon1 = createPolygon(region1);
        Polygon polygon2 = createPolygon(region2);
        return polygon1.intersects(polygon2);
    }

    private static Polygon createPolygon(List<Point> region) {
        Coordinate[] coordinates = region.stream()
                .map(p -> new Coordinate(p.getLon(), p.getLat()))
                .toArray(Coordinate[]::new);
        // A closed linear ring has the same first and last points.
        Coordinate[] closedCoordinates = Stream.concat(Stream.of(coordinates), Stream.of(coordinates[0]))
                .toArray(Coordinate[]::new);
        return GEOMETRY_FACTORY.createPolygon(closedCoordinates);
    }

    public static class Point {
        private final double lon;
        private final double lat;

        public Point(double lon, double lat) {
            this.lon = lon;
            this.lat = lat;
        }

        public double getLon() {
            return lon;
        }

        public double getLat() {
            return lat;
        }
    }
}
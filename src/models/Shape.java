package models;

import java.util.ArrayList;

public class Shape {
    // container of Points
    private ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points.add(point);
    }

    // calculatePerimeter()
    public double calculatePerimeter() {
        double perimeter = 0;
        int n = points.size();
        for (int i = 0; i < n; i++) {
            perimeter += points.get(i).distance(points.get((i + 1) % n));
        }
        return perimeter;
    }

    // getAverageSide()
    public double getAverageSide() {
        if (points.isEmpty()) {
            return 0;
        }
        return calculatePerimeter() / points.size();
    }

    // getLongestSide()
    public double getLongest() {
        double longest = 0;
        int n = points.size();
        for (int i = 0; i < n; i++) {
            longest = Math.max(longest, points.get(i).distance(points.get((i + 1) % n)));
        }
        return longest;
    }

    public int getSize() {
        return points.size();
    }
}
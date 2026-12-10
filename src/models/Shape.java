package models;
import models.Point;
public class Shape {

    // container of Points (e.g. ArrayList<Point>)
    Point[] points = new Point[100];
    int size = 0;
    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points[size] = point;
        size++;
    }
    double perimeter = 0;

    // calculatePerimeter()
    public double calculatePerimeter() {
        for (int i = 0; i < size - 1; i++) {
            perimeter += points[i].distance(points[i + 1]);
        }
        return perimeter;
    }


    // getAverageSide()
    public double getAverageSide() {
        return perimeter / size;
    }


    // getLongestSide()
    public boolean getLongest() {
        return false;
    }
    public int getSize() {
        return size;
    }
}

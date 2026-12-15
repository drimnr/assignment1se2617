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
    double longest = 0;
    // calculatePerimeter()
    public double calculatePerimeter() {
        double p = 0;
        for (int i = 0; i < size; i++) {
            p += points[i].distance(points[(i + 1) % size]);
        }
        this.perimeter = p;
        return perimeter;
    }


    // getAverageSide()
    public double getAverageSide() {
        return this.perimeter / this.size;
    }


    // getLongestSide()
    public double getLongest() {
        for (int i = 0; i < size; i++) {
            this.longest = Math.max(this.longest, points[i].distance(points[(i + 1) % size]));
        }
        return this.longest;
    }
    public int getSize() {
        return this.size;
    }
}

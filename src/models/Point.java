package models;

public class Point {
    private double x;
    private double y;



    // constructor having both parameters
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public String getXY() {
        return this.x + " " + this.y;
    }
    // distance(Point dest) - distance from current point to the dest point
    public double distance(Point dest) {
        return Math.sqrt((dest.x - this.x) * (dest.x - this.x) + (dest.y - this.y) * (dest.y - this.y));
    }
    // toString
}

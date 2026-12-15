import models.Point;
import models.Shape;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("src/source");

        Scanner sc = new Scanner(file);
        Shape shape = new Shape();
        sc.useLocale(Locale.US);
        while (sc.hasNext()) {
            double x = sc.nextDouble();
            double y = sc.nextDouble();

            Point point = new Point(x, y);
            shape.addPoint(point);
        }
        sc.close();
        System.out.println("Perimeter: " + shape.calculatePerimeter());
        System.out.println("Avg. Side: " + shape.getAverageSide());
        System.out.println("Longest Side: " + shape.getLongest());
    }
}

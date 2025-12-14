import models.Point;
import models.Shape;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) throws FileNotFoundException {

        File file = new File("src/source");
        Scanner sc = new Scanner(file);

        Shape shape = new Shape();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();

            // заменяем запятые на пробелы
            line = line.replace(",", " ");

            Scanner lineScanner = new Scanner(line);

            double x = lineScanner.nextDouble();
            double y = lineScanner.nextDouble();

            Point point = new Point(x, y);
            shape.addPoint(point);
        }

        System.out.println("Perimeter: " + shape.calculatePerimeter());
        System.out.println("Longest side: " + shape.getLongestSide());
        System.out.println("Average side: " + shape.getAverageSide());
    }
}
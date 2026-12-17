import java.util.Scanner;

abstract class Shape {
    abstract double calc_area();

    abstract double calc_volume();
}

class Sphere extends Shape {
    double radius;

    Sphere(double radius) {
        this.radius = radius;
    }

    double calc_area() {
        return 4 * Math.PI * radius * radius;
    }

    double calc_volume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }
}

class Cone extends Shape {
    double radius, height;

    Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    double calc_area() {
        return Math.PI * radius * (radius + Math.sqrt(height * height + radius * radius));
    }

    double calc_volume() {
        return (1.0 / 3.0) * Math.PI * radius * radius * height;
    }
}

class Cylinder extends Shape {
    double radius, height;

    Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    double calc_area() {
        return 2 * Math.PI * radius * (radius + height);
    }

    double calc_volume() {
        return Math.PI * radius * radius * height;
    }
}

class box extends Shape {
    double length, width, height;

    box(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    double calc_area() {
        return 2 * (length * width + length * height + width * height);
    }

    double calc_volume() {
        return length * width * height;
    }
}

public class modelarea {
    static void show(String name, Shape s) {
        System.out.println("\n--- " + name + " ---");
        System.out.println("Area: " + s.calc_area());
        System.out.println("Volume: " + s.calc_volume());
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius of sphere: ");
        Shape sphere = new Sphere(sc.nextDouble());
        System.out.print("Enter radius and height of cone: ");
        Shape cone = new Cone(sc.nextDouble(), sc.nextDouble());
        System.out.print("Enter radius and height of cylinder: ");
        Shape cylinder = new Cylinder(sc.nextDouble(), sc.nextDouble());
        System.out.print("Enter length, width, and height of box: ");
        Shape box = new box(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        show("Sphere", sphere);
        show("Cone", cone);
        show("Cylinder", cylinder);
        show("Box", box);

        sc.close();
    }
}
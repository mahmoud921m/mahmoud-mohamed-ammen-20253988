public class Rectangle {
    private double length;
    private double width;

    public Rectangle() {
        length = 0;
        width = 0;
    }

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }

    public boolean isSquare() {
        return length == width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}


import java.util.Scanner;

public class JavaApplication77 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = input.nextDouble();

        System.out.print("Enter width: ");
        double width = input.nextDouble();

        Rectangle r = new Rectangle(length, width);

        System.out.println("Length: " + r.getLength());
        System.out.println("Width: " + r.getWidth());
        System.out.println("Area: " + r.calculateArea());
        System.out.println("Is Square: " + r.isSquare());
    }
}
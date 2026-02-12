package app;

public class Main {

    public static double calculateTotalArea(Shape[] shapes) {
        double total = 0;

        for (Shape shape : shapes) {
            total += shape.getArea();
        }

        return total;
    }

    public static void main(String[] args) {

        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle(9);
        shapes[1] = new Square(12);
        shapes[2] = new Triangle(6, 6);

        double totalArea = calculateTotalArea(shapes);

        System.out.println("Total area: " + totalArea);
    }
}
package dev.himanshu.switchExpression;

public class ShapeAreaCalculator {
    public static void main(String[] args) {
        Shape shape1 = new Circle(5);
        Shape shape2 = new Rectangle(4, 6);
        Shape shape3 = new Triangle(3, 4);
        System.out.println("Area of shape1: " + calculateArea(shape1));
        System.out.println("Area of shape2: " + calculateArea(shape2));
        System.out.println("Area of shape3: " + calculateArea(shape3));
    }
    static double calculateArea(Shape shape) {
        return switch (shape) {
            case Circle c -> Math.PI * c.radius() * c.radius(); // Calculate area for Circle
            case Rectangle r -> r.width() * r.height(); // Calculate area for Rectangle
            case Triangle t when t.base() > 0 && t.height() > 0 -> 0.5 * t.base() * t.height(); // Calculate area for Triangle with guard condition
            default -> throw new IllegalArgumentException("Unknown shape: " + shape);
            /*
            * default case is not required if you don't use guard conditions. Because Shape is a sealed interface
            * */
        };
    }
}

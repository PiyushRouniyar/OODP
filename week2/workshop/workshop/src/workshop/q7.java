package workshop;

abstract class ShapeQ7 {

    abstract double area();

}

class CircleQ7 extends ShapeQ7 {

    double radius;

    CircleQ7(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}

class RectangleQ7 extends ShapeQ7 {

    double length;
    double width;

    RectangleQ7(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

public class q7 {
    public static void main(String[] args) {

        CircleQ7 circle = new CircleQ7(5);

        RectangleQ7 rectangle = new RectangleQ7(10, 5);

        System.out.println("Area of Circle: " + circle.area());

        System.out.println("Area of Rectangle: " + rectangle.area());
    }
}

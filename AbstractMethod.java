abstract class Shape {
    public abstract void calculateArea();
}

class cricle extends Shape {
    @Override
    public void calculateArea() {
        float radius = 5; // Example value
        float area = 3.14f * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}

class square extends Shape {
    @Override
    public void calculateArea() {
        int side = 4; // Example value
        int area = side * side;
        System.out.println("Area of Square: " + area);
    }

    // Overloaded method for demonstration (optional)
    public void calculateArea(int side) {
        int area = side * side;
        System.out.println("Area of Square: " + area);
    }
}

public class AbstractMethod {
    public static void main(String args[]) {
        // cricle circle = new cricle();
        // circle.calculateArea();
        // square square = new square();
        // square.calculateArea();
        // square.calculateArea(5); // Calling overloaded method
        // // Note: Overloaded method is not abstract, so it can be called directly.
        // If you want to call the abstract method, you need to use the class name.
        Shape shape = new square(); // Polymorphism
        shape.calculateArea(); // Calls the overridden method in square class
    }
}

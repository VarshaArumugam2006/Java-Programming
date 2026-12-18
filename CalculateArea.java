

public class CalculateArea {
    static void calculateArea(double radius) {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
    static void calculateArea(int length, int breadth) {
        int area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
    static void calculateArea(int side) {
        int area = side * side;
        System.out.println("Area of Square: " + area);
    }

    public static void main(String[] args) {

        calculateArea(5.0);  // Circle
        calculateArea(10, 5); // Rectangle
        calculateArea(4);    // Square

    }
}

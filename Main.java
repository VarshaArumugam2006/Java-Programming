interface Multiply {
    int calculate(int a, int b);
}
public class Main {
    public static void main(String[] args) {
        Multiply m = (a, b) -> a * b;
        int result = m.calculate(10, 5);
        System.out.println("Multiplication : " + result);
    }
}
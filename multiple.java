public class multiple {

    static int mul(int a, int b) {
        return a * b;
    }

    static int mul(int a, int b, int c) {
        return a * b * c;
    }

    static double mul (double a, double b) {
        return a * b;
    }

    public static void main(String[] args) {

        System.out.println(mul(10, 20));
        System.out.println(mul(10, 20, 30));
        System.out.println(mul(10.5, 20.5));

    }
}


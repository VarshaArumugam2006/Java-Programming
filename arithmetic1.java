public class arithmetic1 {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30,50,};

        try {
            int result = 10/2;
            System.out.println(result);
            System.out.println(numbers[2]);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid Array index");
        }

        System.out.println("Program Completed");
    }
}
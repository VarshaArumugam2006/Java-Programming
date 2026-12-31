public class method {

    public static <T> void display(T value) {
        System.out.println("Value : " + value);
    }

    public static void main(String[] args) {

        display(100);
        display("Java Program");
        display(45.67);
        display('A');
    }
}
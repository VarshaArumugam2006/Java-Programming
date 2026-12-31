import java.util.ArrayList;

public class Main2 {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("ABC");
        names.add("XYZ");
        names.add("GHZ");
        names.add("XXY");

        names.forEach(name -> System.out.println(name));
    }
}
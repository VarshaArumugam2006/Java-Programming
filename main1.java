
import java.util.*;
public class main1 {
    public static void main(String[] args) {
        ArrayList<String> shoppingItem = new ArrayList<>();
        shoppingItem.add("Milk");
        shoppingItem.add("Bread");
        shoppingItem.add("chocolate");
        shoppingItem.add("oil");
        shoppingItem.add("egg");
        shoppingItem.add("chicken");
        shoppingItem.set(2, "juice");
        System.out.println("After updating shoppingItem : " + shoppingItem);
        System.out.println("Fifth shoppingItem exists : " + shoppingItem.contains("egg"));
        shoppingItem.remove(3);
        System.out.println("After deleting 4th shoppingItem : " + shoppingItem);
        System.out.println("Display final shoppingItem : " + shoppingItem);
    }
}

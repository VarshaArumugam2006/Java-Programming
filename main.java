import java.util.*;
public class main{
    public static void main(String[] args){
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(85);
        marks.add(90);
        marks.add(70);
        marks.add(85);
        marks.add(55);
        Collections.sort(marks);
        System.out.println("Ascending order");
        System.out.println(marks);
        Collections.sort(marks,Collections.reverseOrder());
        System.out.println("Descending order");
        System.out.println(marks);
    }
} 

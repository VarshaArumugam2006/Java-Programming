import java.util.*;
public class subject{
    public static void main(String[] args){
        ArrayList<String>subjects = new ArrayList<>();
        subjects.add("Java");
        subjects.add("Python");
        subjects.add("AIML");
        subjects.add("C++");
        subjects.add("Data Structures");
        ListIterator<String>itr = subjects.listIterator();
        System.out.println("Forward Direction : ");
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        System.out.println();
        System.out.println("Backward Direction : ");
        while(itr.hasPrevious()){
            System.out.println(itr.previous());
        }
    }
}
import java.util.*;
public class iterator{
    public static void main(String[] args){
        ArrayList<String>students = new ArrayList<>();
        students.add("Varsha");
        students.add("Saru");
        students.add("Vami");
        students.add("dhanu");
        Iterator<String> itr = students.iterator();
        while(itr.hasNext()){
            String name = itr.next();
            if(name.equals("Varsha")){
                itr.remove();
            }
        }
        System.out.println("Update Students List : ");
        System.out.println(students);
    }
}
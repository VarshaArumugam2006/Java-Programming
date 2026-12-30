import java.util.*;

public class course1{
    public static void main(String[] args){
        LinkedHashSet<String> course = new LinkedHashSet<>();
        course.add("java");
        course.add("aiml");
        course.add("SQL");
        System.out.println(course);
        System.out.println(course.size());
        System.out.println(course.contains("SQL"));
        System.out.println(course.remove("C++"));
        System.out.println(course);

        
    }
}        
import java.util.HashSet;

public class course{
    public static void main(String[] args){
        HashSet<String> course = new HashSet<>();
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

public class parameter {
    String name;
    int age;
    parameter(String n , int a){
        name = n;
        
    }
    
    void display() {
        System.out.println("Student name: " + name);
        System.out.println("Student Age: " + age);
    }

    public static void main(String[] args) {
        parameter s1 = new parameter("ABC", 21);
        parameter s2 = new parameter("XYZ",20);
        s1.display();
    }
}

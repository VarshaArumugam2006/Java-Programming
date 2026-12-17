public class instance1 {
    String StudentName;
    int rollNumber;
    int mark;
    void display() {
        System.out.println("StudentName: " + StudentName);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("mark:" + mark);
    }

    public static void main(String[] args) {
        
        instance1 s1 = new instance1();
        s1.StudentName = "Varsha";
        s1.rollNumber = 101;
        s1.mark = 95;
        s1.display();
    }
}
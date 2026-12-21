class Student3 {
    private String name;
    private int marks;
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setmarks(int marks) {
        if (marks > 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks");
        }
    }
    public int getmarks() {
        return marks;
    }
}
public class Main22 {
    public static void main(String[] args) {
        Student3 e1 = new Student3();
        e1.setName("Arun");
        e1.setmarks(101);
        System.out.println("Student Name: " + e1.getName());
        System.out.println("Student Marks: " + e1.getmarks());
    }
}
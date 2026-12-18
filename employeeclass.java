
import java.util.Scanner;

class Employee {
    String name;
    int salary;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        System.out.print("Enter employee 1 name: ");
        e1.name = sc.next();

        System.out.print("Enter salary: ");
        e1.salary = sc.nextInt();

        System.out.print("Enter employee 2 name: ");
        e2.name = sc.next();

        System.out.print("Enter salary: ");
        e2.salary = sc.nextInt();

        System.out.print("Enter employee 3 name: ");
        e3.name = sc.next();

        System.out.print("Enter salary: ");
        e3.salary = sc.nextInt();

        if (e1.salary > e2.salary && e1.salary > e3.salary) {
            System.out.println("Highest Salary: " + e1.name);
            System.out.println("Salary: " + e1.salary);
        }
        else if (e2.salary > e1.salary && e2.salary > e3.salary) {
            System.out.println("Highest Salary: " + e2.name);
            System.out.println("Salary: " + e2.salary);
        }
        else {
            System.out.println("Highest Salary: " + e3.name);
            System.out.println("Salary: " + e3.salary);
        }

        sc.close();
    }
}

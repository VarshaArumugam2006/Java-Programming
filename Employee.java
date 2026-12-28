
import java.util.*;

class Employee {
    protected String name;
    protected double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }
}

class Manager extends Employee {
    Manager(String name, double salary) {
        super(name, salary);
    }

    double calculateSalary() {
        return baseSalary * 1.20;
    }
}

class Intern extends Employee {
    Intern(String name, double salary) {
        super(name, salary);
    }

    double calculateSalary() {
        return baseSalary * 0.50;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Employee[] arr = new Employee[n];
        double total = 0;

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String name = sc.next();
            double salary = sc.nextDouble();

            if (type.equalsIgnoreCase("E"))
                arr[i] = new Employee(name, salary);
            else if (type.equalsIgnoreCase("M"))
                arr[i] = new Manager(name, salary);
            else
                arr[i] = new Intern(name, salary);
        }

        for (Employee e : arr) {
            double s = e.calculateSalary();
            System.out.printf("%s %.2f%n", e.name, s);
            total += s;
        }

        System.out.printf("total %.2f%n", total);
        sc.close();
    }
}

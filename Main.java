
class thisstudent {

    String name = "varsha";

    void display() {
        System.out.println(name);
    }

    void show(thisstudent s) {
        s.display();
    }

    void callDisplay() {
        show(this);
    }
}

public class Main {
    public static void main(String[] args) {

        thisstudent s1 = new thisstudent();

        s1.callDisplay();
    }
}


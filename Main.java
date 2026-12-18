
import java.util.Scanner;
import java.util.Random;

class Game {

    void play() {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        System.out.print("Enter your choice: ");
        int user = sc.nextInt();

        int computer = random.nextInt(3) + 1;

        System.out.println("Computer choice: " + computer);

        if (user == computer) {
            System.out.println("Match Draw!");
        }
        else if ((user == 1 && computer == 3) ||
                 (user == 2 && computer == 1) ||
                 (user == 3 && computer == 2)) {
            System.out.println("You Win!");
        }
        else if (user >= 1 && user <= 3) {
            System.out.println("Computer Wins!");
        }
        else {
            System.out.println("Invalid Choice!");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Game obj = new Game();

        obj.play();
    }
}

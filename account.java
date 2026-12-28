import java.util.Scanner;
public class account {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter account number: ");
        int number = sc.nextInt();
        System.out.println("Enter account balance : ");
        Double balance = sc.nextDouble();
        System.out.println("Enter withdrawal amount : ");
        double amount = sc.nextDouble();
        try {
            if(amount > balance  || amount <=0){
                throw new IllegalArgumentException("Invalid amount");
            }
            System.out.println("Remaining balance : " + (balance - amount));
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }

    
}

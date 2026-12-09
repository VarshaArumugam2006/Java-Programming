import java.util.Scanner;
public class Scanner1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your favourite food:");
        String food = sc.nextLine();
        System.out.println("Enter your favourite color:");
        String color = sc.nextLine();
        System.out.println("Enter your achievements count:");
        int achievements  = sc.nextInt();
        System.out.println(food);
        System.out.println(color);
        System.out.println(achievements);
        sc.close();
     }    
}

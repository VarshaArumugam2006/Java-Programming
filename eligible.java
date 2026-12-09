import java.util.Scanner;

public class eligible {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age:");
        int age = sc.nextInt();
        System.out.print("Enter your citizenship status:");
        String citizenshipstatus = sc.next();
        if(age>=18){
            System.out.println("You are eligible to vote");
            if(citizenshipstatus.equals("Indian")  && age>=18){
                System.out.println("You are eligible for Indian citizenship");
            }else{
                System.out.println("You are not eligible for Indian citizenship");
            }
        }else{    
            System.out.println("You are not eligible to vote");
        }
        sc.close();
    }    
}
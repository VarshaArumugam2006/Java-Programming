import java.util.Scanner;

public class ifelsestatement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your marks:");
        int marks = sc.nextInt();
        if(marks>=35){
            System.out.println("You are pass");
        }else{
            System.out.println("You are fail");
        }
        sc.close();
    }
    
}

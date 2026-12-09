import java.util.Scanner;
public class leap {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year:");
        int year = sc.nextInt();
        if(year%4==0){
            System.out.println("the given year is leap year");

        }else{
            System.out.println("the given year is not a leap year");

        }
        sc.close();
    }
    
}

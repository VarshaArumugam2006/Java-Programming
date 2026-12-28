import java.util.Scanner;
public class age1{
    static void checkage(int age) throws Exception{
        if(age < 18){
            throw new Exception("Not eligibile");
        }
        System.out.println("Eligibile for registration");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age: ");
        int age = sc.nextInt();
        try {
            checkage(age);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}






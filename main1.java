public class main1 {
    public static void main(String[] args){
        try {
            int a = 10;
            int b = 0;
            int result = a/b;
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("not divisible by zero");
        }
        System.out.println("Program Completed");
    }
    
}

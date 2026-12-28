public class throw1 {
    public static void main(String[] args){
        int age = 15;
        try {
            if( age < 18){
                throw new ArithmeticException("Not eligibile to vote");
            }
            System.out.println("Eligibile to vote");
            
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Program Completed");
    }

    
}

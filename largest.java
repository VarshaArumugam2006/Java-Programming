import java.util.Scanner;
public class largest {
    public static void main(String[] arrgs){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows:");
        int rows = sc.nextInt();
        System.out.print("Enter cols:");
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        System.out.println("Enter matrix of elements:");
        for(int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < cols ; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int max = arr [0][0];
        for(int i = 0 ; i < rows ; i ++){
            for( int j = 0 ; j < cols ; j++){
                if(arr[i][j] > max){
                    max = arr[i][j];
                }
            }
        }
        System.out.println("Largest elements = " + max);
        sc.close();
    }
    
}

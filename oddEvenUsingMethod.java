import java.util.Scanner;
public class oddEvenUsingMethod {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int num =sc.nextInt();
        checkEvenOdd(num);
        
        sc.close();
    }
        static void checkEvenOdd(int num) {
            if (num%2==0) {
                System.out.println("even");
            }
            else{
                System.out.println("odd");
            }
        }
    
}
import java.util.Scanner;

public class countEvenOddDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a=sc.nextInt();
        countEvenOddDigitsMethod( a );
        sc.close();
    }

        static void countEvenOddDigitsMethod( int a ){
            int evenCount=0;
            int oddCount=0;
            while (a>0) {
                int digit=a%10;
                a=a/10;
                if (digit%2==0) {
                    evenCount++;
                }
                else{
                    oddCount++;
                }
            }
            System.out.println("even numbers: " +evenCount);
            System.out.println("odd numbers: " +oddCount);
        }
}

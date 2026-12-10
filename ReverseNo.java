import java.util.Scanner;

public class ReverseNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("digit: ");
        int a = sc.nextInt();
         
        while (a>0) {
            int digit= a%10;
            a=a/10;
            System.out.print(digit);
        }

        sc.close();
    }
}

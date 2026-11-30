import java.util.Scanner;

public class sumOfDigitsUsingMethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        sumOfDigits(a);
        sc.close();
    }
    static void sumOfDigits(int a){
        int sum=0;
        while (a>0) {
            int digit=a%10;
            a=a/10;
            sum=sum+digit;
        }
        System.out.println(sum);
    }
}

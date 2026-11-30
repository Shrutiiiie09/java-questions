import java.util.Scanner;

public class PalindromeUsingMethod1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        CheckPalindrome(a);
        sc.close();
    }

        static void CheckPalindrome(int a){
            int original=a;
            int rev=0;
            while(a!=0) {
                int digit=a%10;
                a=a/10;
                rev = rev * 10 + digit;
            }
            if (rev==original) {
                 System.out.println("palindrome");
            }else{
                System.out.println("not palindrome");
            }
            
           
        }
}

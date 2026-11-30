import java.util.Scanner;

public class Gcd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        findGCD(a,b);
        sc.close();
    }
        static void findGCD(int a, int b){
            while (b !=0) {
                 int temp = b;
                 b = a%b;
                 a = temp;
            }
            System.out.println(a);
        }
}

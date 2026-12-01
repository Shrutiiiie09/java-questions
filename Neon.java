import java.util.Scanner;

public class Neon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        NeonNumber(a);
        sc.close();
    }

    static void NeonNumber(int a){
        int original=a;
        int square = a * a;
        int sum = 0;

        while (square!=0) {
            int digit=square%10;
            square=square/10;
            sum=sum+digit;
        }
        if (sum==original) {
            System.out.println("neon");
        }
        else{
            System.out.println("not neon");
        }
    }
}

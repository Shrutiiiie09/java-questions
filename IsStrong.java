import java.util.Scanner;

public class IsStrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number = ");
        int n=sc.nextInt();
        Strong(n);
        sc.close();
    }

    static void Strong(int n){

        int original=n;
        int sum = 0;

        
        while (n != 0) {
            int digit= n%10;
            n=n/10;
            int fact=1;

            for(int i=1; i<=digit; i++){
                fact=fact*i;
        }
         sum=sum+fact;
    }
        if (sum == original) {
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}

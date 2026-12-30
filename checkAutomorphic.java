import java.util.Scanner;

public class checkAutomorphic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter values: ");
        int n=sc.nextInt();
        Automorphic(n);
        sc.close();
    }
    static void Automorphic(int n){
        int original=n;
        int divisor = 1;
        int square = n * n;
        while (n>0) {
            n=n/10;
            divisor=divisor*10;
        }
        if (square%divisor==original) {
            System.out.println("Automorphic");
        }
        else{
            System.out.println("not Automorphic");
        }
    }
}

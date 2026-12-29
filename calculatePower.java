import java.util.Scanner;

public class calculatePower {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter base = ");
        int base = sc. nextInt();
        System.out.print("enter exponent = ");
        int exponent = sc.nextInt();
        CheckPower(base,exponent);
        sc.close();
    }
    static void CheckPower(int base, int exponent){
        int result = 1;
        for(int i=1; i<=exponent; i++){
            result=result*base;
        }
        System.out.println("the result is: " +result);
    }
}

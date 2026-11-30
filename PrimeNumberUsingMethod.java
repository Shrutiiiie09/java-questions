import java.util.Scanner;

public class PrimeNumberUsingMethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num= sc.nextInt();
        CheckPrime(num);
        sc.close();
    }

    static void CheckPrime(int num){
        boolean isPrime= true;

        if(num<=1){
            isPrime=false;
        }else{
            for(int i=2; i<num; i++){
                if (num%i==0) {
                    isPrime=false;
                    break;
                }
            }
        }
        if (isPrime) {
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}

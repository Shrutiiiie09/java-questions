import java.util.Scanner;

public class SecondLargest1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        SecondLargestDigit(a);
        sc.close();
    }

    static void SecondLargestDigit(int a){
        int largest=-1;
        int secondLargest=-1;

        while (a>0) {
            int digit=a%10;
            a=a/10;
        
        if (digit>largest) {
            secondLargest=largest;
            largest=digit;
        }
        if (digit<largest && digit>secondLargest) {
            secondLargest=digit;
        }
    }
    System.out.println(secondLargest);
}
}
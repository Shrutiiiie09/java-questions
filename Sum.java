import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int sum = 0;
      
        for (int i = 0; i<=n; i++) {

            System.out.println(sum = sum+i);
        }
        System.out.println(sum);
        sc.close();
    }
}

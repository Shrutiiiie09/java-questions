import java.util.Scanner;

public class Lcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("num: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        findLcm(a,b);
        sc.close();
    }

        static int findGcd(int a, int b){
             while (b !=0) {
                 int temp = b;
                 b = a%b;
                 a = temp;
            }
            return(a);
        }
        static void findLcm(int a, int b){
            int findGcd = findGcd(a, b);
            

           int Lcm = (a * b) / findGcd;
            System.out.println(Lcm);
        }
}

import java.util.Scanner;

public class PrintArray1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter values: ");

        // Accept array size
        int n = sc.nextInt();

        // Create an array
        int[] arr = new int[n];

        // Accept array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Print array elements
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
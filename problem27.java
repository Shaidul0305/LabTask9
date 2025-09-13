import java.util.Scanner;

public class problem27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the size of the array
        int n = sc.nextInt();

        // Create an array capable of holding n integers
        int[] arr = new int[n];

        // Read n integers and store them in the array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Print each element of the array (locked code in editor)
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
        
        sc.close();
    }
}
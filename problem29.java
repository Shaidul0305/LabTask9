import java.util.Scanner;

public class problem29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        // Read array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int count = 0;

        // Loop over all subarrays
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];   // Sum elements from i to j
                if (sum < 0) {
                    count++;
                }
            }
        }

        System.out.println(count);
        sc.close();
    }
}
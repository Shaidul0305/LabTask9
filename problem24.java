import java.util.*;
import java.math.BigDecimal;

public class problem24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] arr = new String[n];

        // Read numbers as strings to preserve format
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }

        // Sort in descending numerical order using BigDecimal
        Arrays.sort(arr, new Comparator<String>() {
            public int compare(String a, String b) {
                BigDecimal ba = new BigDecimal(a);
                BigDecimal bb = new BigDecimal(b);
                return bb.compareTo(ba); // descending order
            }
        });

        // Print in original format
        for (String s : arr) {
            System.out.println(s);
        }

        sc.close();
    }
}

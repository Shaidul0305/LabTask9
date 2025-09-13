import java.util.*;
import java.math.BigInteger;

public class problem25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the large integer as a string
        String number = sc.nextLine();
        BigInteger n = new BigInteger(number);

        // Use isProbablePrime with certainty 10 (higher values increase accuracy)
        if (n.isProbablePrime(10)) {
            System.out.println("prime");
        } else {
            System.out.println("not prime");
        }

        sc.close();
    }
}
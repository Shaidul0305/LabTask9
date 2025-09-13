import java.util.*;
import java.math.BigInteger;

public class problem26{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the two numbers as strings
        String aStr = sc.nextLine();
        String bStr = sc.nextLine();

        // Convert strings to BigInteger
        BigInteger a = new BigInteger(aStr);
        BigInteger b = new BigInteger(bStr);

        // Compute sum and product
        BigInteger sum = a.add(b);
        BigInteger product = a.multiply(b);

        // Print results
        System.out.println(sum);
        System.out.println(product);

        sc.close();
    }
}

import java.util.Scanner;

public class problem18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        sc.close();

        // Remove leading/trailing spaces
        s = s.trim();

        if (s.isEmpty()) {
            System.out.println(0);
            return;
        }

        // Split on one or more non-alphabetic characters
        String[] tokens = s.split("[^A-Za-z]+");

        // Print the number of tokens
        System.out.println(tokens.length);

        // Print each token on a new line
        for (String token : tokens) {
            System.out.println(token);
        }
    }
}

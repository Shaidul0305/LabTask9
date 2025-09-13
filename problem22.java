 import java.util.*;
import java.util.regex.*;

class UsernameValidator {
    // Regex to match valid usernames
    public static final String regularExpression = "^[A-Za-z][A-Za-z0-9_]{7,29}$";
}

public class problem22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        Pattern pattern = Pattern.compile(UsernameValidator.regularExpression);

        for (int i = 0; i < n; i++) {
            String username = sc.nextLine();
            Matcher matcher = pattern.matcher(username);
            if (matcher.matches()) {
                System.out.println("Valid");
            } else {
                System.out.println("Invalid");
            }
        }

        sc.close();
 }
}


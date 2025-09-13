import java.util.Scanner;

public class problem14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        int start = sc.nextInt();
        int end = sc.nextInt();

        // print substring from start to end-1 (since end is exclusive)
        System.out.println(s.substring(start, end));
    }
}

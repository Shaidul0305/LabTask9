import java.util.ArrayList;
import java.util.Scanner;

public class problem30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // number of lines
        ArrayList<ArrayList<Integer>> lines = new ArrayList<>();

        // Read n lines
        for (int i = 0; i < n; i++) {
            int d = sc.nextInt(); // number of integers in this line
            ArrayList<Integer> line = new ArrayList<>();
            for (int j = 0; j < d; j++) {
                line.add(sc.nextInt());
            }
            lines.add(line);
        }

        int q = sc.nextInt(); // number of queries

        // Process queries
        for (int i = 0; i < q; i++) {
            int x = sc.nextInt(); // line number (1-based)
            int y = sc.nextInt(); // position in line (1-based)

            try {
                System.out.println(lines.get(x - 1).get(y - 1));
            } catch (IndexOutOfBoundsException e) {
                System.out.println("ERROR!");
            }
        }

        sc.close();
    }
}


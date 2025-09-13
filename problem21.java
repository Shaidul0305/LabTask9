import java.util.*;

public class problem21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read initial number of elements
        int n = sc.nextInt();
        List<Integer> list = new ArrayList<>();

        // Read elements into the list
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        // Read number of queries
        int q = sc.nextInt();
        sc.nextLine(); 

        for (int i = 0; i < q; i++) {
            String queryType = sc.nextLine();

            if (queryType.equals("Insert")) {
                String[] params = sc.nextLine().split(" ");
                int index = Integer.parseInt(params[0]);
                int value = Integer.parseInt(params[1]);
                list.add(index, value); // Insert value at index
            } else if (queryType.equals("Delete")) {
                int index = Integer.parseInt(sc.nextLine());
                list.remove(index); // Remove element at index
            }
        }

        // Print the final list
        for (int num : list) {
            System.out.print(num + " ");
        }
        sc.close();
    }
}

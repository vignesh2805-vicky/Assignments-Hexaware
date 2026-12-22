
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<String, List<String>> graph = new HashMap<>();

        System.out.print("Enter number of stages: ");
        int n = sc.nextInt();

        // Create stages
        for (int i = 0; i < n; i++) {

            System.out.print("Enter stage name: ");

            String stage = sc.next();

            graph.put(stage, new ArrayList<>());
        }

        System.out.print("Enter number of connections: ");
        int edges = sc.nextInt();

        // Create connections
        for (int i = 0; i < edges; i++) {

            System.out.print("Enter from stage: ");
            String from = sc.next();

            System.out.print("Enter to stage: ");
            String to = sc.next();

            graph.get(from).add(to);
        }

        System.out.print("Enter starting stage: ");
        String start = sc.next();

        // BFS
        Queue<String> queue = new LinkedList<>();

        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        System.out.println("BFS Traversal:");

        while (!queue.isEmpty()) {

            String current = queue.poll();

            System.out.print(current + " ");

            for (String next : graph.get(current)) {

                if (!visited.contains(next)) {

                    visited.add(next);

                    queue.add(next);
                }
            }
        }

        sc.close();
    }
}



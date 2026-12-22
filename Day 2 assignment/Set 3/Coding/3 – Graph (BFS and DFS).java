
import java.util.*;

public class Main {

    // BFS to find shortest route
    static void bfs(
        HashMap<String, ArrayList<String>> graph,
        String start,
        String end) {

        Queue<String> queue = new LinkedList<>();

        HashSet<String> visited = new HashSet<>();

        HashMap<String, String> parent = new HashMap<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {

            String current = queue.poll();

            if (current.equals(end)) {
                break;
            }

            for (String next : graph.get(current)) {

                if (!visited.contains(next)) {

                    visited.add(next);

                    parent.put(next, current);

                    queue.add(next);
                }
            }
        }

        if (!visited.contains(end)) {

            System.out.println("Route Not Found");
            return;
        }

        // Build shortest route
        ArrayList<String> path = new ArrayList<>();

        String current = end;

        while (current != null) {

            path.add(current);

            current = parent.get(current);
        }

        Collections.reverse(path);

        System.out.println("Shortest Route:");

        for (String hub : path) {
            System.out.print(hub + " ");
        }

        System.out.println();

        System.out.println(
            "Total Hops: " + (path.size() - 1));
    }

    // DFS to find reachable hubs
    static void dfs(
        HashMap<String, ArrayList<String>> graph,
        String current,
        HashSet<String> visited) {

        visited.add(current);

        System.out.print(current + " ");

        for (String next : graph.get(current)) {

            if (!visited.contains(next)) {

                dfs(graph, next, visited);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, ArrayList<String>> graph =
            new HashMap<>();

        System.out.print("Enter number of hubs: ");
        int n = sc.nextInt();

        // Create hubs
        for (int i = 0; i < n; i++) {

            String hub = sc.next();

            graph.put(hub, new ArrayList<>());
        }

        System.out.print("Enter number of routes: ");
        int edges = sc.nextInt();

        // Connect hubs
        for (int i = 0; i < edges; i++) {

            String from = sc.next();

            String to = sc.next();

            graph.get(from).add(to);

            graph.get(to).add(from);
        }

        System.out.print("Enter starting hub: ");
        String start = sc.next();

        System.out.print("Enter destination hub: ");
        String end = sc.next();

        bfs(graph, start, end);

        System.out.print("Enter central depot: ");
        String depot = sc.next();

        System.out.println("Reachable Hubs:");

        HashSet<String> visited = new HashSet<>();

        dfs(graph, depot, visited);

        sc.close();
    }
}

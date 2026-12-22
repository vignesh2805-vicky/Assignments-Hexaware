
import java.util.*;

public class Main {

    static String[] services = {
        "Cart", "Pricing", "Inventory",
        "Payment", "Notification"
    };

    static ArrayList<Integer>[] graph =
        new ArrayList[5];

    // Create graph
    static void createGraph() {

        for (int i = 0; i < 5; i++) {
            graph[i] = new ArrayList<>();
        }

        // Add dependencies
        graph[2].add(1); // Inventory -> Pricing
        graph[2].add(3); // Inventory -> Payment
        graph[1].add(0); // Pricing -> Cart
        graph[3].add(0); // Payment -> Cart
        graph[3].add(4); // Payment -> Notification
    }

    // BFS
    static void bfs() {

        int[] indegree = new int[5];

        // Count incoming edges
        for (int i = 0; i < 5; i++) {
            for (int next : graph[i]) {
                indegree[next]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();

        // Start with services having no dependencies
        for (int i = 0; i < 5; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        int count = 0;

        System.out.println("BFS Deployment Order:");

        while (!queue.isEmpty()) {

            int current = queue.remove();

            System.out.print(services[current] + " ");
            count++;

            // Check connected services
            for (int next : graph[current]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.add(next);
                }
            }
        }

        if (count != 5) {
            System.out.println("\nCycle detected!");
        }
        else {
            System.out.println("\nNo cycle found!");
        }
    }

    // DFS
    static boolean dfs(int node, int[] visited) {

        // Currently visiting this node
        if (visited[node] == 1) {
            return false;
        }

        // Already completed
        if (visited[node] == 2) {
            return true;
        }

        visited[node] = 1;

        for (int next : graph[node]) {

            if (!dfs(next, visited)) {
                return false;
            }
        }

        visited[node] = 2;

        return true;
    }

    // Check cycle using DFS
    static void checkCycle() {

        int[] visited = new int[5];

        for (int i = 0; i < 5; i++) {

            if (visited[i] == 0) {

                if (!dfs(i, visited)) {
                    System.out.println("DFS: Cycle detected!");
                    return;
                }
            }
        }

        System.out.println("DFS: No cycle found!");
    }

    public static void main(String[] args) {

        createGraph();

        System.out.println("WITHOUT CYCLE");

        bfs();
        checkCycle();

        // Add circular dependency
        graph[0].add(2); // Cart -> Inventory

        System.out.println("\nAFTER ADDING CYCLE");

        bfs();
        checkCycle();
    }
}


import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, HashSet<String>> parcels =
            new HashMap<>();

        System.out.print("Enter number of scans: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter tracking number: ");
            String tracking = sc.next();

            System.out.print("Enter hub name: ");
            String hub = sc.next();

            // Check whether parcel exists
            if (!parcels.containsKey(tracking)) {

                parcels.put(tracking, new HashSet<>());
            }

            // Get the hubs of this parcel
            HashSet<String> hubs = parcels.get(tracking);

            // Check duplicate scan
            if (hubs.contains(hub)) {

                System.out.println("Duplicate Scan");

            }
            else {

                hubs.add(hub);

                System.out.println("New Scan");
            }
        }

        sc.close();
    }
}

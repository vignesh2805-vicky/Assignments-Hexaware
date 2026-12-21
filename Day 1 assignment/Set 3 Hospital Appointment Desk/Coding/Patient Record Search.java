
import java.util.Random;

public class PatientSearch {

    // Linear Search
    static int linearSearch(int[] patients, int target) {

        for (int i = 0; i < patients.length; i++) {

            if (patients[i] == target) {
                return i;
            }
        }

        return -1;
    }

    // Binary Search
    static int binarySearch(int[] patients, int target) {

        int low = 0;
        int high = patients.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (patients[mid] == target) {
                return mid;
            }

            else if (patients[mid] < target) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] patients = new int[20000];

        // Creating 20,000 sorted patient IDs
        for (int i = 0; i < patients.length; i++) {
            patients[i] = 1001 + i;
        }

        int[] targets = new int[1000];
        Random random = new Random(42);

        // Creating 1,000 patient IDs to search
        for (int i = 0; i < targets.length; i++) {
            targets[i] = patients[random.nextInt(patients.length)];
        }

        // Warm-up
        for (int target : targets) {
            linearSearch(patients, target);
            binarySearch(patients, target);
        }

        // Measure Linear Search
        long startLinear = System.nanoTime();

        for (int target : targets) {
            linearSearch(patients, target);
        }

        long endLinear = System.nanoTime();

        // Measure Binary Search
        long startBinary = System.nanoTime();

        for (int target : targets) {
            binarySearch(patients, target);
        }

        long endBinary = System.nanoTime();

        double linearTime =
            (endLinear - startLinear) / 1_000_000.0;

        double binaryTime =
            (endBinary - startBinary) / 1_000_000.0;

        System.out.println("Total Patient Records: 20000");
        System.out.println("Total Lookups: 1000");

        System.out.println("\nLinear Search Time: "
                + linearTime + " ms");

        System.out.println("Binary Search Time: "
                + binaryTime + " ms");
    }
}


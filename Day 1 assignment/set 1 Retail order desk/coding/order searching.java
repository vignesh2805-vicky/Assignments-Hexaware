
public class Main {

    static int linearSearch(int[] orders, int target) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == target) {
                return i;
            }
        }
        return -1;
    }

    static int binarySearch(int[] orders, int target) {
        int low = 0;
        int high = orders.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (orders[mid] == target) {
                return mid;
            } else if (orders[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] orders = {101, 102, 103, 104, 105};

        int target = 104;

        int linear = linearSearch(orders, target);
        int binary = binarySearch(orders, target);

        System.out.println("Linear Search:");
        System.out.println("Order found at index: " + linear);

        System.out.println("Binary Search:");
        System.out.println("Order found at index: " + binary);
    }
}


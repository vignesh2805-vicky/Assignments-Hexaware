
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

class Order {
    int orderId;
    int amount;

    Order(int orderId, int amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    public String toString() {
        return "Order ID: " + orderId + ", Amount: " + amount;
    }
}

public class Main {

    // O(n^2) - Bubble Sort
    static void bubbleSort(Order[] orders) {
        int n = orders.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (orders[j].amount < orders[j + 1].amount) {
                    Order temp = orders[j];
                    orders[j] = orders[j + 1];
                    orders[j + 1] = temp;
                }
            }
        }
    }

    // O(n log n) - Merge Sort
    static void mergeSort(Order[] orders, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSort(orders, left, mid);
            mergeSort(orders, mid + 1, right);

            merge(orders, left, mid, right);
        }
    }

    static void merge(Order[] orders, int left, int mid, int right) {
        Order[] temp = new Order[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {
            if (orders[i].amount >= orders[j].amount) {
                temp[k++] = orders[i++];
            } else {
                temp[k++] = orders[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = orders[i++];
        }

        while (j <= right) {
            temp[k++] = orders[j++];
        }

        for (int x = 0; x < temp.length; x++) {
            orders[left + x] = temp[x];
        }
    }

    public static void main(String[] args) {

        // Small sample to display sorted output
        Order[] sample = {
            new Order(101, 500),
            new Order(102, 200),
            new Order(103, 800),
            new Order(104, 300),
            new Order(105, 700)
        };

        Order[] bubble = sample.clone();
        Order[] merge = sample.clone();
        Order[] builtIn = sample.clone();

        bubbleSort(bubble);
        mergeSort(merge, 0, merge.length - 1);

        Arrays.sort(builtIn,
            (a, b) -> Integer.compare(b.amount, a.amount));

        System.out.println("Bubble Sort:");
        for (Order o : bubble) {
            System.out.println(o);
        }

        System.out.println("\nMerge Sort:");
        for (Order o : merge) {
            System.out.println(o);
        }

        System.out.println("\nBuilt-in Sort:");
        for (Order o : builtIn) {
            System.out.println(o);
        }

        // Benchmark using 10,000 records
        int n = 10000;
        Order[] data = new Order[n];

        Random random = new Random(10);

        for (int i = 0; i < n; i++) {
            data[i] = new Order(i + 1, random.nextInt(100000));
        }

        Order[] bubbleData = data.clone();
        Order[] mergeData = data.clone();
        Order[] builtInData = data.clone();

        long start, end;

        start = System.nanoTime();
        bubbleSort(bubbleData);
        end = System.nanoTime();
        System.out.println("\nBubble Sort Time: "
            + (end - start) / 1_000_000.0 + " ms");

        start = System.nanoTime();
        mergeSort(mergeData, 0, mergeData.length - 1);
        end = System.nanoTime();
        System.out.println("Merge Sort Time: "
            + (end - start) / 1_000_000.0 + " ms");

        start = System.nanoTime();
        Arrays.sort(builtInData,
            (a, b) -> Integer.compare(b.amount, a.amount));
        end = System.nanoTime();
        System.out.println("Built-in Sort Time: "
            + (end - start) / 1_000_000.0 + " ms");
    }
}


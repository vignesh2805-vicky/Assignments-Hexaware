
public class Main {

    public static void main(String[] args) {

        int[] a = {10, 30, 50};

        int[] b = {20, 40, 60};

        int[] result = new int[6];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < a.length && j < b.length) {

            if (a[i] < b[j]) {

                result[k] = a[i];
                i++;
            }
            else {

                result[k] = b[j];
                j++;
            }

            k++;
        }

        while (i < a.length) {

            result[k] = a[i];

            i++;
            k++;
        }

        while (j < b.length) {

            result[k] = b[j];

            j++;
            k++;
        }

        System.out.println("Merged List:");

        for (int value : result) {

            System.out.print(value + " ");
        }
    }
}


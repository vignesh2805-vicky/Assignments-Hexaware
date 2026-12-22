
public class Main {

    public static void main(String[] args) {

        int[] claims = {
            120, 150, 180, 90, 110, 130, 140
        };

        int count = 0;
        int max = 0;

        for (int i = 0; i < claims.length; i++) {

            if (claims[i] > 100) {

                count++;

                if (count > max) {
                    max = count;
                }
            }
            else {

                count = 0;
            }
        }

        System.out.println(
            "Longest Consecutive Days: " + max);
    }
}

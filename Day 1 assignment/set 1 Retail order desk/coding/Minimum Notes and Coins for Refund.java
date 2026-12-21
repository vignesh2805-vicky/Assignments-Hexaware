
import java.util.Arrays;

public class Main {

    // Greedy Algorithm
    static void greedy(int amount, int[] coins) {

        int count = 0;
        int remaining = amount;

        System.out.println("Greedy Result:");

        for (int coin : coins) {

            int number = remaining / coin;

            if (number > 0) {
                System.out.println(
                    coin + " x " + number
                );

                count += number;
                remaining %= coin;
            }
        }

        if (remaining != 0) {
            System.out.println("Exact refund not possible");
        } else {
            System.out.println("Total coins: " + count);
        }
    }

    // Dynamic Programming
    static void dynamicProgramming(int amount, int[] coins) {

        int[] dp = new int[amount + 1];
        int[] lastCoin = new int[amount + 1];

        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {

            for (int coin : coins) {

                if (coin <= i && dp[i - coin] != Integer.MAX_VALUE) {

                    if (dp[i - coin] + 1 < dp[i]) {
                        dp[i] = dp[i - coin] + 1;
                        lastCoin[i] = coin;
                    }
                }
            }
        }

        System.out.println("\nDynamic Programming Result:");

        if (dp[amount] == Integer.MAX_VALUE) {
            System.out.println("Exact refund not possible");
            return;
        }

        int remaining = amount;

        while (remaining > 0) {
            int coin = lastCoin[remaining];

            System.out.println("Coin: " + coin);
            remaining -= coin;
        }

        System.out.println("Total coins: " + dp[amount]);
    }

    public static void main(String[] args) {

        int amount = 6;

        int[] coins = {4, 3, 1};

        greedy(amount, coins);

        dynamicProgramming(amount, coins);
    }
}



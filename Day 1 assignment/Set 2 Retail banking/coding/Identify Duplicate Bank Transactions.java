
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.HashMap;

class Transaction {
    String transactionId;
    String accountId;
    long amount;
    String merchant;
    LocalDateTime time;

    Transaction(String transactionId, String accountId,
                long amount, String merchant, String time) {

        this.transactionId = transactionId;
        this.accountId = accountId;
        this.amount = amount;
        this.merchant = merchant;
        this.time = LocalDateTime.parse(time);
    }
}

public class DuplicateTransaction {

    public static void main(String[] args) {

        Transaction[] transactions = {
            new Transaction("T101", "A101", 500,
                    "Amazon", "2026-12-21T10:00:00"),

            new Transaction("T102", "A102", 300,
                    "Flipkart", "2026-12-21T10:01:00"),

            new Transaction("T103", "A101", 500,
                    "Amazon", "2026-12-21T10:00:45"),

            new Transaction("T104", "A101", 700,
                    "Amazon", "2026-12-21T10:02:00")
        };

        HashMap<String, LocalDateTime> map = new HashMap<>();

        for (Transaction t : transactions) {

            String key = t.accountId + "|" +
                         t.amount + "|" + t.merchant;

            if (map.containsKey(key)) {

                LocalDateTime previousTime = map.get(key);

                long seconds = Duration.between(
                        previousTime, t.time).getSeconds();

                if (seconds <= 60) {
                    System.out.println(
                        "Duplicate Transaction: " + t.transactionId);
                }
            }

            map.put(key, t.time);
        }
    }
}


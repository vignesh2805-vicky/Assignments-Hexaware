
import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        HashSet<String> claims = new HashSet<>();

        String[] policy = {
            "POL123",
            "POL456",
            " pol123 ",
            "POL789",
            "pol456"
        };

        String[] date = {
            "2026-12-10",
            "2026-12-11",
            "2026-12-10",
            "2026-12-12",
            "2026-12-11"
        };

        for (int i = 0; i < policy.length; i++) {

            String p = policy[i]
                    .replace(" ", "")
                    .toLowerCase();

            String d = date[i];

            String key = p + "|" + d;

            if (claims.contains(key)) {

                System.out.println(
                    "Duplicate Claim: " + policy[i]);

            }
            else {

                claims.add(key);

                System.out.println(
                    "New Claim: " + policy[i]);
            }
        }

        System.out.println(
            "Total Unique Claims: " + claims.size());
    }
}


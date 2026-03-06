import java.util.*;

class UsernameAvailabilityChecker {

    // username -> userId
    private HashMap<String, Integer> users = new HashMap<>();

    // username -> attempt frequency
    private HashMap<String, Integer> attempts = new HashMap<>();

    // check if username is available
    public boolean checkAvailability(String username) {

        attempts.put(username, attempts.getOrDefault(username, 0) + 1);

        return !users.containsKey(username);
    }

    // register a new user
    public void registerUser(String username, int userId) {
        users.put(username, userId);
    }

    // suggest similar usernames
    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        suggestions.add(username + "1");
        suggestions.add(username + "2");
        suggestions.add(username.replace("_", "."));

        return suggestions;
    }

    // get most attempted username
    public String getMostAttempted() {

        String most = "";
        int max = 0;

        for (Map.Entry<String, Integer> entry : attempts.entrySet()) {

            if (entry.getValue() > max) {
                max = entry.getValue();
                most = entry.getKey();
            }
        }

        return most + " (" + max + " attempts)";
    }
}

public class Main {

    public static void main(String[] args) {

        UsernameAvailabilityChecker system = new UsernameAvailabilityChecker();

        // sample existing users
        system.registerUser("john_doe", 1);
        system.registerUser("admin", 2);

        System.out.println("checkAvailability(\"john_doe\") → "
                + system.checkAvailability("john_doe"));

        System.out.println("checkAvailability(\"jane_smith\") → "
                + system.checkAvailability("jane_smith"));

        System.out.println("suggestAlternatives(\"john_doe\") → "
                + system.suggestAlternatives("john_doe"));

        // simulate attempts
        system.checkAvailability("admin");
        system.checkAvailability("admin");
        system.checkAvailability("admin");

        System.out.println("Most Attempted → "
                + system.getMostAttempted());
    }
}
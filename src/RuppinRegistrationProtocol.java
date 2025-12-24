import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RuppinRegistrationProtocol {

    private enum State {
        ASK_REGISTER,
        ASK_USERNAME,
        ASK_PASSWORD,
        ASK_STATUS,
        ASK_YEARS,
        DONE
    }

    private State state = State.ASK_REGISTER;
    private Client currentClient;

    private static List<Client> clients =
            Collections.synchronizedList(new ArrayList<>());

    public String processInput(String input) {

        if (state == State.ASK_REGISTER && input == null) {
            return "Do you want to register? (yes/no)";
        }

        switch (state) {

        case ASK_REGISTER:
            if (input.equalsIgnoreCase("no")) {
                state = State.DONE;
                return "Bye.";
            }
            state = State.ASK_USERNAME;
            return "Enter a username:";

        case ASK_USERNAME:
            if (usernameExists(input)) {
                return "Username already exists. Choose another one:";
            }
            currentClient = new Client(input, "", "", 0);
            state = State.ASK_PASSWORD;
            return "OK. Enter a strong password:";

        case ASK_PASSWORD:
            if (!isStrongPassword(input)) {
                return "Password not strong enough. "
                     + "Password must contain: "
                     + "- at least 9 characters "
                     + "- one uppercase letter "
                     + "- one lowercase letter "
                     + "- one digit "
                     + "Try again:";
            }
            currentClient.setPassword(input);
            state = State.ASK_STATUS;
            return "Password accepted.What is your academic status? (student/teacher/other)";

        case ASK_STATUS:
            currentClient.setStatus(input);
            state = State.ASK_YEARS;
            return "How many years have you been at Ruppin?";

        case ASK_YEARS:
            try {
                int years = Integer.parseInt(input);
                currentClient.setYears(years);
            } catch (NumberFormatException e) {
                return "Please enter a number for years:";
            }
            clients.add(currentClient);
            state = State.DONE;
            return "Registration complete.Bye.";

        case DONE:
            return "Bye.";
        }

        return "Bye.";
    }


    private boolean usernameExists(String username) {
        for (Client c : clients) {
            if (c.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }

    private boolean isStrongPassword(String password) {
        if (password.length() < 9)
            return false;

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
        }
        return hasUpper && hasLower && hasDigit;
    }
}

import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * Instance-based replacement for the static SafeInput utility.
 * Construct with no args to use System.in or pass a Scanner for testing.
 */
public class SafeInputObj {
    private final Scanner pipe;

    /** Default constructor uses System.in */
    public SafeInputObj() {
        this.pipe = new Scanner(System.in);
    }

    /** Constructor that uses the provided Scanner (useful for tests). */
    public SafeInputObj(Scanner scanner) {
        this.pipe = scanner == null ? new Scanner(System.in) : scanner;
    }

    /**
     * Prompts until the user enters a non-empty string.
     *
     * @param prompt prompt text shown to the user
     * @return trimmed non-empty string
     */
    public String getNonZeroLenString(String prompt) {
        String ret;
        do {
            System.out.print(prompt + ": ");
            ret = pipe.nextLine().trim();
            if (ret.length() == 0) {
                System.out.println("Input cannot be empty. Try again.");
            }
        } while (ret.length() == 0);
        return ret;
    }

    /**
     * Prompts until the user enters an integer within the inclusive range.
     *
     * @param prompt prompt text
     * @param low    inclusive lower bound
     * @param high   inclusive upper bound
     * @return validated integer
     */
    public int getRangedInt(String prompt, int low, int high) {
        int value;
        while (true) {
            System.out.print(String.format("%s (%d - %d): ", prompt, low, high));
            String line = pipe.nextLine().trim();
            try {
                value = Integer.parseInt(line);
                if (value < low || value > high) {
                    System.out.println("Value out of range. Try again.");
                    continue;
                }
                return value;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid integer. Try again.");
            }
        }
    }

    /**
     * Prompts until the user enters a double (no range).
     *
     * @param prompt prompt text
     * @return parsed double
     */
    public double getDouble(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String line = pipe.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    /**
     * Prompts until the user enters 'Y' or 'N' (case-insensitive).
     *
     * @param prompt prompt text
     * @return true for Y, false for N
     */
    public boolean getYNConfirm(String prompt) {
        while (true) {
            System.out.print(prompt + " [Y/N]: ");
            String line = pipe.nextLine().trim();
            if (line.equalsIgnoreCase("Y") || line.equalsIgnoreCase("YES")) return true;
            if (line.equalsIgnoreCase("N") || line.equalsIgnoreCase("NO")) return false;
            System.out.println("Please enter Y or N.");
        }
    }

    /**
     * Prompts until the user enters a string that matches the provided regex.
     *
     * @param prompt prompt text
     * @param regex  regular expression to validate against
     * @return validated string
     */
    public String getRegExString(String prompt, String regex) {
        Pattern p = Pattern.compile(regex);
        while (true) {
            System.out.print(prompt + ": ");
            String line = pipe.nextLine().trim();
            if (p.matcher(line).matches()) return line;
            System.out.println("Input does not match required format. Try again.");
        }
    }

    /**
     * Prompts until the user enters an integer (no range).
     *
     * @param prompt prompt text
     * @return parsed integer
     */
    public int getInt(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String line = pipe.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid integer. Try again.");
            }
        }
    }

    /**
     * Closes the underlying scanner if it is not System.in.
     * Call this when you created the SafeInputObj with a test Scanner.
     */
    public void close() {
        try {
            pipe.close();
        } catch (Exception ignored) { }
    }
}

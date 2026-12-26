import java.io.FileWriter;
import java.util.Formatter;

public class ResultStore {

    public static boolean appendResult(String path, String name, int score, String outcome) {
        if (path == null || path.trim().isEmpty()) {
            return false;
        }

        if (!isValidName(name) || !isValidOutcome(outcome) || score < 0) {
            return false;
        }

        FileWriter fw = null;
        Formatter f = null;
        try {
            fw = new FileWriter(path, true);
            f = new Formatter(fw);
            f.format("%s|%d|%s\n", name, score, outcome);
            return true;
        } catch (Exception e) {
            return false;
        } finally {
            if (f != null) {
                f.close();
            }
        }
    }

    private static boolean isValidName(String name) {
        if (name == null || name.length() < 1 || name.length() > 20) {
            return false;
        }
        for (int i = 0 ; i < name.length() ; i++) {
            char c = name.charAt(i);
            boolean valid = (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '_' || c == '-';
            if (!valid) return false;
        }
        return true;
    }
    private static boolean isValidOutcome(String outcome) {
        return outcome != null && (outcome.equals("VICTORY") || outcome.equals("DEFEAT") || outcome.equals("ABANDONED"));
    }

    public static String[][] loadRecords(String path) {
        return new String[0][3]; // Stage 4
    }

    public static int highestWinningScore(String[][] records) {
        return -1; // Stage 4
    }
}

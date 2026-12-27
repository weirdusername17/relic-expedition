import java.io.FileWriter;
import java.nio.file.Paths;
import java.util.Formatter;
import java.util.Scanner;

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

    public static String[][] loadRecords(String path) {
        if (path == null || path.trim().isEmpty()) {
            return new String[0][3];
        }
        int counter = 0;
        Scanner explorer = null;
        try {
            explorer = new Scanner(Paths.get(path));
            while (explorer.hasNextLine() && counter < 50) {
                String line = explorer.nextLine();
                if (isValidLine(line)) {
                    counter++;
                }
            }
        } catch (Exception e) {
            return new String[0][3];
        } finally {
            if (explorer != null) explorer.close();
        }

        if (counter == 0) {
            return new String[0][3];
        }

        String[][] result = new String[counter][3];
        int index = 0;
        Scanner reader = null;
        try {
            reader = new Scanner(Paths.get(path));
            while (reader.hasNextLine() && index < counter) {
                String line = reader.nextLine();
                if (isValidLine(line)) {
                String[] parts = line.split("\\|", -1);
                result[index][0] = parts[0];
                result[index][1] = parts[1];
                result[index][2] = parts[2];
                index++;
                }
            }

        } catch (Exception e) {
            return new String[0][3];
        } finally {
            if (reader != null) {
                reader.close();
            }
        }
        return result;
    }

    public static int highestWinningScore(String[][] records) {
        if (records == null || records.length == 0) {
            return -1;
        }

        int maxScore = -1;
        for (int i = 0; i < records.length; i++) {
            if (records[i] != null && records[i].length == 3) {
                if ("VICTORY".equals(records[i][2])) {
                    try {
                        int score = Integer.parseInt(records[i][1]);
                        if (score > maxScore) {
                            maxScore = score;
                        }
                    } catch (Exception e) {

                    }
                }
            }
        }
        return maxScore;
    }

    private static boolean isValidLine(String line) {
        if (line == null || line.isEmpty()) {
            return false;
        }
        String[] parts = line.split("\\|", -1);
        if (parts.length != 3) {
            return false;
        }
        String name = parts[0];
        String score = parts[1];
        String outcome = parts[2];

        return isValidName(name) && isValidScore(score) && isValidOutcome(outcome);
    }

    private static boolean isValidName(String name) {
        if (name == null || name.length() < 1 || name.length() > 20) {
            return false;
        }
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            boolean valid = (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '-' || c == '_';
            if (!valid) return false;
        }
        return true;
    }

    private static boolean isValidScore(String score) {
        if (score == null || score.isEmpty()) {
            return false;
        }
        for (int i = 0; i < score.length(); i++) {
            char c = score.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        try {
            int value = Integer.parseInt(score);
            return value >= 0;
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean isValidOutcome(String outcome) {
        return outcome != null && (outcome.equals("VICTORY") || outcome.equals("DEFEAT") || outcome.equals("ABANDONED"));
    }
}

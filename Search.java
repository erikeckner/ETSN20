
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;

public class Search {

    public static void main(String[] args) {

        boolean ignoreCase = false;
        String pattern;
        String filename;

        if (args.length == 2) {
            pattern = args[0];
            filename = args[1];

        } else if (args.length == 3 && args[0].equals("-i")) {
            ignoreCase = true;
            pattern = args[1];
            filename = args[2];

        } else {
            System.err.println("Usage: java Search [-i] <pattern> <file>");
            return;
        }

        if (ignoreCase) {
            pattern = pattern.toLowerCase(Locale.ROOT);
        }

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(filename))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String searchLine = ignoreCase
                        ? line.toLowerCase(Locale.ROOT)
                        : line;

                if (searchLine.contains(pattern)) {
                    System.out.println(line);
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Search {

    public static void main(String[] args) {

        if (args.length != 2) {
            System.out.println("Usage: java Search <pattern> <file>");
            return;
        }

        String pattern = args[0];
        String filename = args[1];

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(filename))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (line.contains(pattern)) {
                    System.out.println(line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}

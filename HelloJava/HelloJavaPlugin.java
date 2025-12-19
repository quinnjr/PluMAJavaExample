import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class HelloJavaPlugin {
    private String content = "";

    public HelloJavaPlugin() {}

    public void input(String inputFile) {
        StringBuilder buffer = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                buffer.append(line).append(System.lineSeparator());
            }
        } catch (IOException e) {
            System.out.println("[HelloJavaPlugin] Failed to read " + inputFile + ": " + e.getMessage());
        }
        content = buffer.toString();
    }

    public void run() {
        content = content.toUpperCase().trim();
    }

    public void output(String outputFile) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write("[HelloJavaPlugin] Output\n");
            writer.write(content);
            writer.write(System.lineSeparator());
        } catch (IOException e) {
            System.out.println("[HelloJavaPlugin] Failed to write " + outputFile + ": " + e.getMessage());
        }
    }
}


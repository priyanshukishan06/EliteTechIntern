import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

/**
 * FileUtility - A Java class to read, write, and modify text files.
 */
public class FileHandlingUtility {

    /**
     * Writes content to a file. Creates the file if it doesn't exist,
     * or overwrites existing content.
     */
    public static void writeFile(Path filePath, String content) {
        try {
            Files.writeString(filePath, content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("[SUCCESS] Written to: " + filePath);
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to write file: " + e.getMessage());
        }
    }

    /**
     * Reads and displays content line by line from a file.
     */
    public static void readFile(Path filePath) {
        try {
            if (!Files.exists(filePath)) {
                System.out.println("[WARNING] File does not exist at: " + filePath);
                return;
            }

            System.out.println("\n--- Reading: " + filePath.getFileName() + " ---");
            List<String> lines = Files.readAllLines(filePath);
            for (int i = 0; i < lines.size(); i++) {
                System.out.printf("Line %d: %s%n", (i + 1), lines.get(i));
            }
            System.out.println("-----------------------------------\n");
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to read file: " + e.getMessage());
        }
    }

    /**
     * Appends content to the end of an existing file.
     */
    public static void appendToFile(Path filePath, String content) {
        try {
            Files.writeString(filePath, content, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            System.out.println("[SUCCESS] Appended content successfully.");
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to append to file: " + e.getMessage());
        }
    }

    /**
     * Replaces target text within a file with new text.
     */
    public static void modifyFileContent(Path filePath, String targetText, String newText) {
        try {
            if (!Files.exists(filePath)) {
                System.out.println("[WARNING] File does not exist for modification.");
                return;
            }

            String content = Files.readString(filePath);
            if (content.contains(targetText)) {
                String updatedContent = content.replace(targetText, newText);
                Files.writeString(filePath, updatedContent, StandardOpenOption.TRUNCATE_EXISTING);
                System.out.println("[SUCCESS] Replaced '" + targetText + "' with '" + newText + "'.");
            } else {
                System.out.println("[INFO] Target text '" + targetText + "' not found.");
            }
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to modify file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Path filePath = Paths.get("sample.txt");

        System.out.println("=== Demonstrating File Operations ===\n");

        // 1. Write
        System.out.println("1. Writing initial file...");
        writeFile(filePath, "This is my custom text!\nWelcome to the Java File Utility.\nThis is a sample document.");

        // 2. Read
        System.out.println("\n2. Reading initial content...");
        readFile(filePath);

        // 3. Append
        System.out.println("3. Appending a line...");
        appendToFile(filePath, "\nAppended Line: Execution completed successfully.");

        // 4. Modify
        System.out.println("\n4. Modifying file text...");
        modifyFileContent(filePath, "sample document", "modified test document");

        // 5. Final Read
        System.out.println("\n5. Reading final state...");
        readFile(filePath);

        System.out.println("=== Operations Complete ===");
    }
}
import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileInspector {

    public static void main(String[] args) {


        JFileChooser chooser = new JFileChooser(new File("src"));
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {

            File selectedFile = chooser.getSelectedFile();
            System.out.println("Reading file: " + selectedFile.getName());
            System.out.println("--------------------------------------");

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            try (Scanner scanner = new Scanner(selectedFile)) {

                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    System.out.println(line);

                    lineCount++;


                    if (!line.isEmpty()) {
                        String[] words = line.trim().split("\\s+");
                        wordCount += words.length;
                    }

                    // Count characters (including spaces)
                    charCount += line.length();
                }

            } catch (IOException e) {
                System.out.println("Error reading the file.");
                e.printStackTrace();
            }

            // Print summary report
            System.out.println("\n=========== SUMMARY REPORT ===========");
            System.out.println("File name: " + selectedFile.getName());
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of characters: " + charCount);
            System.out.println("======================================");

        } else {
            System.out.println("No file selected.");
        }
    }
}

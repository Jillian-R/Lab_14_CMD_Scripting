import javax.swing.*;
import java.io.File;

public class FileScan {

    public static void main(String[] args) {

        File selectedFile = null;

        // --- Case 1: Command-line argument provided ---
        if (args.length == 1) {
            selectedFile = new File(args[0]);

            // Check if file exists
            if (!selectedFile.exists()) {
                System.err.println("Error: File not found: " + args[0]);
                System.exit(1);
            }

        } else {
            // --- Case 2: No argument → open JFileChooser ---
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Select a file to scan");

            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
            } else {
                System.out.println("No file selected. Exiting.");
                System.exit(0);
            }
        }

        // Now selectedFile is guaranteed to be non-null
        System.out.println("Selected file: " + selectedFile.getAbsolutePath());

        // TODO: Add your scanning/processing logic here
    }
}

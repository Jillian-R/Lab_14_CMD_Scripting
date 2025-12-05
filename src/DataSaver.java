import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();
        boolean keepGoing = true;

        System.out.println("=== DataSaver: CSV Record Creator ===\n");

        while (keepGoing) {

            String firstName = SafeInput.getNonZeroLenString(in,"Enter first name ");
            String lastName = SafeInput.getNonZeroLenString(in,"Enter last name ");


            int idNum = SafeInput.getRangedInt(in,"Enter ID number ", 1, 999999);
            String idStr = String.format("%06d", idNum);

            String email = SafeInput.getNonZeroLenString(in,"Enter email ");

            int yob = SafeInput.getRangedInt(in,"Enter year of birth: ", 1000, 9999);


            String record = String.format("%s, %s, %s, %s, %d",
                    firstName, lastName, idStr, email, yob);

            records.add(record);

            System.out.println("\nRecord added:");
            System.out.println(record + "\n");

            keepGoing = SafeInput.getYNConfirm(in,"Add another record? (y/n): ");
        }


        String fileName = SafeInput.getNonZeroLenString(in,"Enter CSV file name (without extension): ");
        fileName += ".csv";

        
        File outFile = new File("src/" + fileName);

        try (FileWriter writer = new FileWriter(outFile)) {

            for (String rec : records) {
                writer.write(rec + "\n");
            }

            System.out.println("\n======================================");
            System.out.println("Data successfully saved to: " + outFile.getName());
            System.out.println("Location: " + outFile.getAbsolutePath());
            System.out.println("======================================");

        } catch (IOException e) {
            System.out.println("Error writing file.");
            e.printStackTrace();
        }
    }
}

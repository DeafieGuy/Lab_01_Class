import javax.swing.*;
import java.io.*;
import java.util.Scanner;

public class PersonReader {

    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser();
        File selectedFile;

        // Prompt user to choose a file
        System.out.println("Please select your Person data file...");

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            selectedFile = chooser.getSelectedFile();
        } else {
            System.out.println("No file selected. Exiting.");
            return;
        }

        // Display header
        System.out.printf("%-15s %-15s %-15s %-10s %-20s%n",
                "ID", "First Name", "Last Name", "Age", "Email");
        System.out.println("--------------------------------------------------------------------------");

        // Read and display file contents
        try (Scanner inFile = new Scanner(selectedFile)) {

            while (inFile.hasNextLine()) {
                String line = inFile.nextLine().trim();

                if (line.isEmpty()) continue; // skip blank lines

                // Assuming CSV format: id,first,last,age,email
                String[] fields = line.split(",");

                if (fields.length < 5) {
                    System.out.println("Invalid record: " + line);
                    continue;
                }

                String id = fields[0].trim();
                String first = fields[1].trim();
                String last = fields[2].trim();
                String age = fields[3].trim();
                String email = fields[4].trim();

                System.out.printf("%-15s %-15s %-15s %-10s %-20s%n",
                        id, first, last, age, email);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        }
    }
}

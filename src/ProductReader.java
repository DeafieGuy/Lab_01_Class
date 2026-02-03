import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ProductReader {

    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser();
        File selectedFile;

        // Prompt user to choose a file
        System.out.println("Please select your Product data file...");

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            selectedFile = chooser.getSelectedFile();
        } else {
            System.out.println("No file selected. Exiting.");
            return;
        }

        // Display header
        System.out.printf("%-15s %-20s %-30s %-10s%n",
                "ID", "Name", "Description", "Cost");
        System.out.println("--------------------------------------------------------------------------");

        // Read and display file contents
        try (Scanner inFile = new Scanner(selectedFile)) {

            while (inFile.hasNextLine()) {
                String line = inFile.nextLine().trim();

                if (line.isEmpty()) continue; // skip blank lines

                // Assuming CSV format: id,first,last,age,email
                String[] fields = line.split(",");

                if (fields.length < 4) {
                    System.out.println("Invalid record: " + line);
                    continue;
                }

                String id = fields[0].trim();
                String name = fields[1].trim();
                String description = fields[2].trim();
                String cost = fields[3].trim();

                System.out.printf("%-15s %-20s %-30s %-10s%n",
                        id, name, description, cost);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        }
    }
}

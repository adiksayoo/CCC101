import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class BasicFileHandling {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number of students present: ");
        int numStudents = input.nextInt();
        input.nextLine();


        System.out.println("File Name?: ");
        String fileName = input.nextLine();
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("================================\n");
            writer.write("     Attendance of CCC101     \n");
            writer.write("================================\n");
            writer.write("--------------------------------\n");

            for (int i = 1; i <= numStudents; i++) {
                System.out.println("Enter name of student " + i + ": ");
                String studentName = input.nextLine();
                writer.write("\n" + studentName);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
        }

        File file = new File(fileName);
        try (Scanner fileReader = new Scanner(file)) {
            int count = 0;
            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                System.out.println(line);
                count++;
            }

            int studentCount = count - 5;
            System.out.println("");
            System.out.println("--------------------------------");
            System.out.println("===============================");
            System.out.println("Total number of students present: " + studentCount);
            System.out.println("================================");
        }

        catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}

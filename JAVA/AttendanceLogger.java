import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class AttendanceLogger {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Ask for the number of students present
        System.out.print("Enter the number of students present: ");
        int numStudents = input.nextInt();
        input.nextLine(); // Clears the leftover newline so nextLine() works inside the loop

        // 2. Write the title and names to attendance.txt using try-with-resources
        // We omit 'true' in FileWriter so it overwrites the file instead of appending.
        // This ensures today's new attendance list completely replaces the previous day's record.
        try (FileWriter writer = new FileWriter("attendance.txt")) {
            writer.write("Attendance for Programming 101\n");

            for (int i = 1; i <= numStudents; i++) {
                System.out.print("Enter name of student " + i + ": ");
                String name = input.nextLine();
                writer.write(name + "\n");
            }
            System.out.println("\nAttendance saved successfully!\n");

        } catch (IOException e) {
            System.out.println("Error writing to attendance.txt: " + e.getMessage());
        }

        // 3. Read the file back and display its contents and student count
        File file = new File("attendance.txt");
        try (Scanner reader = new Scanner(file)) {
            int lineCount = 0;

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                System.out.println(line);
                lineCount++;
            }

            // Subtract 1 so we do not count the title line
            int studentCount = lineCount - 1;
            System.out.println("Total students recorded: " + studentCount);

        } catch (FileNotFoundException e) {
            System.out.println("Error: attendance.txt was not found.");
        }

        input.close();
    }
}

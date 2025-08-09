import java.io.*;
import java.util.*;

public class NoteManager {
    private static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            showMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    readNotes();
                    break;
                case "2":
                    addNote(scanner);
                    break;
                case "3":
                    deleteNotes();
                    break;
                case "4":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n==== Text Note Manager ====");
        System.out.println("1. View all notes");
        System.out.println("2. Add a note");
        System.out.println("3. Delete all notes");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    private static void readNotes() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("\nNo notes yet!");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 1;
            System.out.println("\n--- Your Notes ---");
            while ((line = br.readLine()) != null) {
                System.out.println(count++ + ". " + line);
            }
            if (count == 1) {
                System.out.println("No notes yet!");
            }
        } catch (IOException e) {
            System.out.println("Error reading notes: " + e.getMessage());
        }
    }

    private static void addNote(Scanner scanner) {
        System.out.print("\nEnter your note: ");
        String note = scanner.nextLine();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(note);
            bw.newLine();
            System.out.println("Note added successfully!");
        } catch (IOException e) {
            System.out.println("Error writing note: " + e.getMessage());
        }
    }

    private static void deleteNotes() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("All notes deleted!");
            } else {
                System.out.println("Could not delete notes.");
            }
        } else {
            System.out.println("No notes to delete!");
        }
    }
}

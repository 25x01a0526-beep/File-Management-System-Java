import java.util.*;

class FileRecord {
    int id;
    String name;
    String type;
    long size;

    FileRecord(int id, String name,
               String type, long size) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.size = size;
    }

    public String toString() {
        return "ID: " + id +
               " | Name: " + name +
               " | Type: " + type +
               " | Size: " + size + " KB";
    }
}

public class FileManagementSystem {

    static ArrayList<FileRecord> files =
        new ArrayList<>();

    static HashMap<Integer, FileRecord> fileMap =
        new HashMap<>();

    static HashSet<Integer> fileIds =
        new HashSet<>();

    static Scanner sc = new Scanner(System.in);

    // Add file
    static void addFile() {

        System.out.print("Enter File ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (fileIds.contains(id)) {
            System.out.println(
                "File ID already exists!");
            return;
        }

        System.out.print("Enter File Name: ");
        String name = sc.nextLine();

        System.out.print("Enter File Type: ");
        String type = sc.nextLine();

        System.out.print("Enter File Size (KB): ");
        long size = sc.nextLong();
        sc.nextLine();

        if (size < 0) {
            System.out.println("Invalid file size.");
            return;
        }

        FileRecord file =
            new FileRecord(id, name, type, size);

        files.add(file);
        fileMap.put(id, file);
        fileIds.add(id);

        System.out.println(
            "File added successfully!");
    }

    // Display files
    static void displayFiles() {

        System.out.println("\n--- FILE LIST ---");

        if (files.isEmpty()) {
            System.out.println("No files available.");
            return;
        }

        for (FileRecord file : files) {
            System.out.println(file);
        }
    }

    // Search file
    static void searchFile() {

        System.out.print("Enter File ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (fileMap.containsKey(id)) {
            System.out.println(
                "File Found:");
            System.out.println(fileMap.get(id));
        } else {
            System.out.println("File not found.");
        }
    }

    // Rename file
    static void renameFile() {

        System.out.print("Enter File ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        FileRecord file = fileMap.get(id);

        if (file == null) {
            System.out.println("File not found.");
            return;
        }

        System.out.print("Enter New File Name: ");
        String newName = sc.nextLine();

        if (newName.trim().isEmpty()) {
            System.out.println("Invalid file name.");
            return;
        }

        file.name = newName;

        System.out.println(
            "File renamed successfully!");
    }

    // Delete file
    static void deleteFile() {

        System.out.print("Enter File ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        FileRecord file = fileMap.remove(id);

        if (file != null) {
            files.remove(file);
            fileIds.remove(id);

            System.out.println(
                "File deleted successfully!");
        } else {
            System.out.println("File not found.");
        }
    }

    // Sort files
    static void sortFiles() {

        TreeSet<String> sortedNames =
            new TreeSet<>();

        for (FileRecord file : files) {
            sortedNames.add(file.name);
        }

        System.out.println(
            "\n--- SORTED FILE NAMES ---");

        if (sortedNames.isEmpty()) {
            System.out.println("No files available.");
            return;
        }

        for (String name : sortedNames) {
            System.out.println(name);
        }
    }

    // Main method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println(
                "\n===== FILE MANAGEMENT SYSTEM =====");

            System.out.println("1. Add File");
            System.out.println("2. Display Files");
            System.out.println("3. Search File");
            System.out.println("4. Rename File");
            System.out.println("5. Delete File");
            System.out.println("6. Sort Files");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addFile();
                    break;

                case 2:
                    displayFiles();
                    break;

                case 3:
                    searchFile();
                    break;

                case 4:
                    renameFile();
                    break;

                case 5:
                    deleteFile();
                    break;

                case 6:
                    sortFiles();
                    break;

                case 7:
                    System.out.println(
                        "Thank you for using File Management System!");
                    break;

                default:
                    System.out.println(
                        "Invalid choice. Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
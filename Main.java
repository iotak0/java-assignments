import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        ArrayList<Student> stdArrList = new ArrayList<>();
        try (Scanner input = new Scanner(System.in)) {
            stdArrList.add(new Student("Rayan", 20251200, 10));
            stdArrList.add(new Student("Sifa", 20251300, 8.5));
            
            int choice = 0;
            
            while (choice != 4) {
                displayMenu();
                System.out.print("\tEnter your choice: ");
                choice = input.nextInt();
                
                switch (choice) {
                    case 1 -> {
                        input.nextLine();
                        System.out.print("\tEnter Student Name: ");
                        String name = input.nextLine();
                        System.out.print("\tEnter Student Roll Number: ");
                        int roll = input.nextInt();
                        System.out.print("\tEnter Student Marks: ");
                        double marks = input.nextDouble();
                        Student newStd = new Student(name, roll, marks);
                        stdArrList.add(newStd);
                        saveToFile(newStd);
                        System.out.println("\tStudent added successfully.");
                    }
                    case 2 -> {
                        System.out.println("\tStudent Name\tStudent Roll Number\tStudent Marks");
                        for (Student std : stdArrList) {
                            System.out.println("\t" + std.getStudName() + "\t\t" + std.getStudRollNumber() + "\t\t"
                                    + std.getStudMarks());
                        }
                    }
                    case 3 -> {
                        System.out.print("\tEnter Student Roll Number to search: ");
                        int searchRoll = input.nextInt();
                        boolean found = false;
                        for (Student std : stdArrList) {
                            if (std.getStudRollNumber() == searchRoll) {
                                System.out.println("\tStudent Name\tStudent Roll Number\tStudent Marks");
                                System.out.println("\t" + std.getStudName() + "\t\t" + std.getStudRollNumber() + "\t\t"
                                        + std.getStudMarks());
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("\tStudent not found.");
                        }
                    }
                    case 4 -> System.out.println("\tExiting...");
                    default -> System.out.println("\tInvalid choice.");
                }
            }
        }
    }

    static void displayMenu() {
        System.out.println("\n\t1. Add Student");
        System.out.println("\t2. Display Students");
        System.out.println("\t3. Search Student");
        System.out.println("\t4. Exit");
    }

    static void saveToFile(Student std) {
        try {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt", true))) {
                writer.write(std.getStudName() + "\t" + std.getStudRollNumber() + "\t" + std.getStudMarks());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("\tError saving to file.");
        }
    }
}
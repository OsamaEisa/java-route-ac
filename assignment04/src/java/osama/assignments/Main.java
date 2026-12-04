package osama.assignments;

import java.util.Scanner;

public class Main {

  private static Student [] students;
  private static final Scanner scanner = new Scanner(System.in);

  public static void main(String[] args) {

    int arraySize = readNumber("Enter how many students to be added: ");
    while (arraySize <= 0) {
        System.out.println("Invalid Number. The number must be positive.");
      arraySize = readNumber("Enter how many students to be added: ");
    }

    students = new Student[arraySize];


    for (int i = 0; i < students.length; i++) {
      System.out.println("\n--- Student " + (i + 1) + " of " + arraySize + " ---");
      int id = readNumber("Enter ID: ");
      while (findIndexById(id, i) != -1) {
          System.out.println("This Id is already used.");
          id = readNumber("Enter another Id: ");
      }
      String name = readName("Enter name: ");
      double math = readGrade("Enter math grade (0-100): ");
      double science = readGrade("Enter science grade (0-100): ");
      students[i] = new Student(id, name, math, science);
      }

      int userInput;
      do {

        printMenu();

        userInput = readNumber("Choose an option: ");
        switch (userInput) {
            case 1 -> displayAll(students);
            case 2 -> searchById(students);
            case 3 -> updateGrades(students);
            case 4 -> showHighestAverage(students);
            case 5 -> displayPassed(students);
            case 6 -> showPassFailTotals(students);
            case 0 -> System.out.println("Exit...");
            default -> System.out.println("Invalid option. Please try again...");
        }
      } while (userInput != 0);

  } // end of main


    private static void displayAll(Student[] students) {
      System.out.println("Registered students: " + Student.getStudentCount());
      for (Student student : students) {
        student.displayInfo();
      }
  }

    private static void searchById(Student[] students) {
      int id = readNumber("Enter an Id to search: ");
      int index = findIndexById(id, students.length);
      if (index == -1) {
          System.out.println("Student not found!");
      } else {
          students[index].displayInfo();
      }
    }

    private static void updateGrades(Student[] students) {
      int id = readNumber("Enter an Id to update: ");
      int index = findIndexById(id, students.length);
      if (index == -1) {
          System.out.println("Student not found.");
          return;
      }
      double math = readGrade("Enter new math grade (0-100): ");
      double science = readGrade("Enter new science grade (0-100): ");
      students[index].setMathGrade(math);
      students[index].setScienceGrade(science);
      System.out.println("Grades updated:");
      students[index].displayInfo();
    }

    private static void showHighestAverage(Student[] students) {
        Student best = students[0];
        for (int i = 1; i < students.length; i++) {
            if (students[i].getAverage() > best.getAverage()) {
                best = students[i];
            }
        }
        System.out.println("The student with the highest average:");
        best.displayInfo();
    }

    private static void displayPassed(Student[] students) {
        boolean anyPassed = false;
      for (Student student : students) {
        if (student.getAverage() >= 60) {
          student.displayInfo();
          anyPassed = true;
        }
      }
        if (!anyPassed) {
            System.out.println("No students passed...");
        }
    }

    private static void showPassFailTotals(Student[] students) {
      int passed = 0;
      int failed = 0;
      for (int i = 0; i < students.length; i++) {
          if (students[i].getStatus().equals(Student.PASS)) {
              passed++;
          } else {
              failed++;
          }
      }
      System.out.println("Passed: " + passed);
      System.out.println("Failed: " + failed);
    }

    private static int findIndexById(int id, int count) {
      for (int i = 0; i < count; i++) {
          if (students[i].getId() == id) {
              return i;
          }
      }
      return -1;
  }


  private static int readNumber(final String msg) {
    while (true) {
      System.out.print(msg);
      if (scanner.hasNextInt()) {
        int input = scanner.nextInt();
        scanner.nextLine();
        return input;
      }
      System.out.println("Please enter a valid number...");
      scanner.nextLine();
    }
  }

  private static double readGrade(final String msg) {
    while (true) {
      System.out.print(msg);
      if (scanner.hasNextDouble()) {
          double input = scanner.nextDouble();
          scanner.nextLine();
          if (input >= 0 && input <= 100) {
              return input;
          }
          System.out.println("The grade must be between 0 and 100...");
      } else {
          System.out.println("Please enter a number...");
          scanner.nextLine();
      }
  }
  }

  private static String readName(final String msg) {
    while (true) {
      System.out.print(msg);
      final String name = scanner.nextLine().trim();
      if (!name.isEmpty()) {
        return name;
      }
      System.out.println("The name can't be empty...");
    }
  }

    private static void printMenu() {
      System.out.println("\n------- STUDENT GRADE MANAGER ------");
      System.out.println("1. Display all");
      System.out.println("2.  Search by ID");
      System.out.println("3. Update grades");
      System.out.println("4. Highest average");
      System.out.println("5. Display passed students");
      System.out.println("6. Pass & fail totals");
      System.out.println("0. Exit");
  }

}

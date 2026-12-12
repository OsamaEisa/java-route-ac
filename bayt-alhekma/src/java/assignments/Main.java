package assignments;

import assignments.library.*;

import java.util.Scanner;

public class Main {

  private static final Scanner scanner = new Scanner(System.in);
  private static final Library library = new Library();

  public static void main(String[] args) {
    boolean running = true;
    while (running) {
      printMenu();
      String choice = readLine("Choose an option: ");
      switch (choice) {
        case "1" -> addItem();
        case "2" -> registerMember();
        case "3" -> library.displayItems();
        case "4" -> library.displayMembers();
        case "5" -> borrowItem();
        case "6" -> returnItem();
        case "0" -> {
          running = false;
          System.out.println("Exiting Bayt Al-Hekma Library!");
        }
        default -> System.out.println("Invalid option '" + choice + "'. Please enter 0-6.");
      }
    }
  }

  private static void printMenu() {
    System.out.println();
    System.out.println("----- Bayt Al-Hekma Library ------");
    System.out.println("1. Add item");
    System.out.println("2. Register member");
    System.out.println("3. Display items");
    System.out.println("4. Display members");
    System.out.println("5. Borrow item");
    System.out.println("6. Return item");
    System.out.println("0. Exit");
  }

  private static void addItem() {
    final String type = readLine("Item type (1 = Book, 2 = Magazine, 3 = DVD): ");
    if (!type.equals("1") && !type.equals("2") && !type.equals("3")) {
      System.out.println("Unknown item type. Nothing was added.");
      return;
    }
    final Integer id = readPositiveInt("Item ID: ");
    if (id == null) return;
    final String title = readRequiredText("Title: ");
    if (title == null) return;

    LibraryItem item;
    if (type.equals("1")) {
      final String author = readRequiredText("Author: ");
      if (author == null) return;
      item = new Book(id, title, author);
    } else if (type.equals("2")) {
      final Integer issue = readPositiveInt("Issue number: ");
      if (issue == null) return;
      item = new Magazine(id, title, issue);
    } else {
      final Integer minutes = readPositiveInt("Duration in minutes: ");
      if (minutes == null) return;
      item = new Dvd(id, title, minutes);
    }

    if (library.addItem(item)) {
      System.out.println("Item added: " + item.getSummary());
    }
  }

  private static void registerMember() {
    final String memberType = readLine("Member Type (1 - Student, 2 - Teacher): ");
    if (!memberType.equals("1") && !memberType.equals("2")) {
      System.out.println("Unknown member Type. Nobody was registered.");
      return;
    }
    final Integer id = readPositiveInt("Membership ID: ");
    if (id == null) return;
    final String name = readRequiredText("Name: ");
    if (name == null) return;

    Member member;
    if (memberType.equals("1")) {
      final Integer grade = readInt("Grade (1-12): ");
      if (grade == null) return;
      if (grade < 1 || grade > 12) {
        System.out.println("Grade must be between 1 and 12. Nobody was registered.");
        return;
      }
      member = new Student(id, name, grade);
    } else {
      final String department = readRequiredText("Department: ");
      if (department == null) return;
      member = new Teacher(id, name, department);
    }

    if (library.registerMember(member)) {
      System.out.println("Member registered: " + member.getSummary());
    }
  }

  private static void borrowItem() {
    final Integer memberId = readInt("Member ID: ");
    if (memberId == null) return;
    final Integer itemId = readInt("Item ID: ");
    if (itemId == null) return;

    if (library.borrowItem(memberId, itemId)) {
      System.out.println("Success: item " + itemId + " is now borrowed by member " + memberId + ".");
    }
  }

  private static void returnItem() {
    final Integer memberId = readInt("Member ID: ");
    if (memberId == null) return;
    final Integer itemId = readInt("Item ID: ");
    if (itemId == null) return;
    final Integer daysLate = readInt("Days late (0 if on time): ");
    if (daysLate == null) return;

    double fee = library.returnItem(memberId, itemId, daysLate);
    if (fee >= 0) {
      System.out.println("Item returned. Late fee: EGP " + String.format("%.2f", fee));
    }
  }

  private static Integer readInt(final String inputMsg) {
    final String input = readLine(inputMsg);
  private static Integer readInt(String prompt) {
    final String input = readLine(prompt);
    try {
      return Integer.parseInt(input);
    } catch (NumberFormatException e) {
      System.out.println("'" + input + "' is not a valid whole number. Action cancelled.");
      return null;
    }
  }

  private static Integer readPositiveInt(final String inputMsg) {
    final Integer value = readInt(inputMsg);
    if (value == null) return null;
    if (value <= 0) {
      System.out.println("The value must be greater than 0. Action cancelled.");
      return null;
    }
    return value;
  }

  private static String readRequiredText(String inputMsg) {
    final String text = readLine(inputMsg);
    if (text.isEmpty()) {
      System.out.println("This field can't be blank. Action cancelled.");
      return null;
    }
    return text;
  }

  private static String readLine(String inputMsg) {
    System.out.print(inputMsg);
    if (!scanner.hasNextLine()) {
      System.out.println();
      System.out.println("Input ended. Exit Bayt Al-Hekma Library.");
      System.exit(0);
    }
    return scanner.nextLine().trim();
  }


}

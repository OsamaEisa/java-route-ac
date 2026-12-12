package assignments.library;

public class Library {

  private static final int CAPACITY = 10;

  private final LibraryItem[] items = new LibraryItem[CAPACITY];
  private int itemCount = 0;
  private final Member[] members = new Member[CAPACITY];
  private int memberCount = 0;


  public boolean addItem(LibraryItem item) {
    if (item == null) {
      System.out.println("Can't add item: no item was given.");
      return false;
    }
    String error = item.getValidationError();
    if (error != null) {
      System.out.println("Can't add item: " + error);
      return false;
    }
    if (itemCount >= CAPACITY) {
      System.out.println("Can't add item: the catalogue is full (" + CAPACITY + " items).");
      return false;
    }
    if (findItem(item.getId()) != null) {
      System.out.println("Can't add item: an item with ID " + item.getId() + " already exists.");
      return false;
    }
    items[itemCount++] = item;
    return true;
  }

  public boolean registerMember(Member member) {
    if (member == null) {
      System.out.println("Can't register member: no member was given.");
      return false;
    }
    String error = member.getValidationError();
    if (error != null) {
      System.out.println("Can't register member: " + error);
      return false;
    }
    if (memberCount >= CAPACITY) {
      System.out.println("Can't register member: the member register is full (" + CAPACITY + " members).");
      return false;
    }
    if (findMember(member.getId()) != null) {
      System.out.println("Can't register member: a member with ID " + member.getId() + " already exists.");
      return false;
    }
    members[memberCount++] = member;
    return true;
  }

  public LibraryItem findItem(int id) {
    for (int i = 0; i < itemCount; i++) {
      if (items[i].getId() == id) {
        return items[i];
      }
    }
    return null;
  }

  public Member findMember(int id) {
    for (int i = 0; i < memberCount; i++) {
      if (members[i].getId() == id) {
        return members[i];
      }
    }
    return null;
  }

  public boolean borrowItem(int memberId, int itemId) {
    Member member = findMember(memberId);
    if (member == null) {
      System.out.println("Can't borrow: no member with ID " + memberId + ".");
      return false;
    }
    LibraryItem item = findItem(itemId);
    if (item == null) {
      System.out.println("Can't borrow: no item with ID " + itemId + ".");
      return false;
    }
    if (!item.isAvailable()) {
      System.out.println("Can't borrow: item " + itemId + " is already borrowed by member "
              + item.getBorrowerId() + ".");
      return false;
    }
    if (!member.canBorrow()) {
      System.out.println("Can't borrow: " + member.getName() + " already holds the maximum of "
              + member.getBorrowLimit() + " items.");
      return false;
    }
    if (!item.borrowBy(memberId)) {
      System.out.println("Can't borrow: the item could not be assigned.");
      return false;
    }
    member.addBorrowed();
    return true;
  }

  public double returnItem(int memberId, int itemId, int daysLate) {
    Member member = findMember(memberId);
    if (member == null) {
      System.out.println("Can't return: no member with ID " + memberId + ".");
      return -1;
    }
    LibraryItem item = findItem(itemId);
    if (item == null) {
      System.out.println("Can't return: no item with ID " + itemId + ".");
      return -1;
    }
    if (daysLate < 0) {
      System.out.println("Can't return: late days must not be negative.");
      return -1;
    }
    if (item.isAvailable()) {
      System.out.println("Can't return: item " + itemId + " is not currently borrowed.");
      return -1;
    }
    if (item.getBorrowerId() != memberId) {
      System.out.println("Can't return: item " + itemId + " is not held by member " + memberId + ".");
      return -1;
    }
    double fee = item.calculateLateFee(daysLate);
    if (!item.returnBy(memberId)) {
      System.out.println("Can't return: the item could not be released.");
      return -1;
    }
    member.removeBorrowed();
    return fee;
  }

  public void displayItems() {
    if (itemCount == 0) {
      System.out.println("There are no items in the library yet.");
      return;
    }
    for (int i = 0; i < itemCount; i++) {
      System.out.println(items[i].getSummary());
    }
  }

  public void displayMembers() {
    if (memberCount == 0) {
      System.out.println("There are no registered members yet.");
      return;
    }
    for (int i = 0; i < memberCount; i++) {
      System.out.println(members[i].getSummary());
    }
  }

}

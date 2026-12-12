package assignments.library;

public class Member {

  private final int id;
  private final String name;
  private final String typeName;
  private final int borrowLimit;
  private int heldCount;

  protected Member(int id, String name, String typeName, int borrowLimit) {
    this.id = id;
    this.name = (null == name) ? "" : name.trim();
    this.typeName = typeName;
    this.borrowLimit = borrowLimit;
    this.heldCount = 0;
  }

  public int getId() {
    return id;
  }
  public String getName() {
    return name;
  }
  public String getTypeName() {
    return typeName;
  }
  public int getBorrowLimit() {
    return borrowLimit;
  }
  public int getHeldCount() {
    return heldCount;
  }

  public boolean canBorrow() {
    return heldCount < borrowLimit;
  }

  public void addBorrowed() {
    heldCount++;
  }

  public void removeBorrowed() {
    if (heldCount > 0) {
      heldCount--;
    }
  }

  public String getValidationError() {
    if (id <= 0) return "Membership ID must be a positive number.";
    if (name.isEmpty()) return "Name must not be blank.";
    return null;
  }

  public String getExtraDetail() {
    return "";
  }

  public String getSummary() {
    return typeName + " | ID: " + id + " | Name: " + name
            + " | " + getExtraDetail() + " | Held: " + heldCount + "/" + borrowLimit;
  }

}

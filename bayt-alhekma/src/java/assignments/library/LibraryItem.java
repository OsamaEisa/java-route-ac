package assignments.library;

public abstract class LibraryItem {

  private final int id;
  private final String title;
  private final String typeName;
  private final double dailyLateFee;
  private int borrowerId;

  protected LibraryItem(int id, String title, String typeName, double dailyLateFee) {
    this.id = id;
    this.title = (null == title) ? "" : title.trim();
    this.typeName = typeName;
    this.dailyLateFee = dailyLateFee;
    this.borrowerId = 0;
  }

  public int getId() {
    return id;
  }
  public String getTitle() {
    return title;
  }
  public String getTypeName() {
    return typeName;
  }
  public double getDailyLateFee() {
    return dailyLateFee;
  }
  public int getBorrowerId() {
    return borrowerId;
  }

  public boolean isAvailable() {
    return borrowerId == 0;
  }

  public boolean borrowBy(int memberId) {
    if (memberId <= 0 || !isAvailable()) {
      return false;
    }
    borrowerId = memberId;
    return true;
  }

  public boolean returnBy(int memberId) {
    if (memberId <= 0 || borrowerId != memberId) {
      return false;
    }
    borrowerId = 0;
    return true;
  }

  public double calculateLateFee(int daysLate) {
    if (daysLate < 0) return -1;
    return Math.round(dailyLateFee * daysLate * 100.0) / 100.0;
  }

  public String getValidationError() {
    if (id <= 0) return "ID must be a positive number.";
    if (title.isEmpty()) return "Title must not be blank.";
    return null;
  }


  public String getSummary() {
    String status = isAvailable() ? "Available" : "Borrowed by member " + borrowerId;
    return typeName + " * ID: " + id + " * Title: " + title
            + " * " + getExtraDetail() + " * " + status;
  }

  public abstract String getExtraDetail();

}

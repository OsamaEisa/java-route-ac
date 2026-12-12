package assignments.library;

public class Magazine extends LibraryItem {

  private final int issueNumber;

  public Magazine(int id, String title, int issueNumber) {
    super(id, title, "Magazine", 0.25);
    this.issueNumber = issueNumber;
  }

  public int getIssueNumber() {
    return issueNumber;
  }

  @Override
  public String getValidationError() {
    String error = super.getValidationError();
    if (null != error) return error;
    if (issueNumber <= 0) return "Issue number must be greater than 0.";
    return null;
  }

  @Override
  public String getExtraDetail() {
    return "Issue: " + issueNumber;
  }

}

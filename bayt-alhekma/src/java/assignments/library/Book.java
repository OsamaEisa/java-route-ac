package assignments.library;

public class Book extends LibraryItem {

  private final String author;

  public Book(int id, String title, String author) {
    super(id, title, "Book", 0.50);
    this.author = (null == author) ? "" : author.trim();
  }

  public String getAuthor() {
    return author;
  }


  @Override
  public String getValidationError() {
    final String error = super.getValidationError();
    if (null != error) return error;
    if (author.isEmpty()) return "Author can't be blank.";
    return null;
  }

  @Override
  public String getExtraDetail() {
    return "Author: " + author;
  }

}

package assignments.library;

public class Dvd extends LibraryItem {

  private final int durationMinutes;

  public Dvd(int id, String title, int durationMinutes) {
    super(id, title, "DVD", 1.00);
    this.durationMinutes = durationMinutes;
  }

  public int getDurationMinutes() {
    return durationMinutes;
  }

  @Override
  public String getValidationError() {
    String error = super.getValidationError();
    if (null != error) return error;
    if (durationMinutes <= 0) return "Duration must be greater than 0 minutes.";
    return null;
  }

  @Override
  public String getExtraDetail() {
    return "Duration: " + durationMinutes + " minutes";
  }

}

package assignments.library;

public class Student extends Member {

  private final int grade;

  public Student(int id, String name, int grade) {
    super(id, name, "Student", 3);
    this.grade = grade;
  }

  public int getGrade() {
    return grade;
  }

  @Override
  public String getValidationError() {
    String error = super.getValidationError();
    if (error != null) return error;
    if (grade < 1 || grade > 12) return "Grade must be between 1 and 12.";
    return null;
  }

  @Override
  public String getExtraDetail() {
    return "Grade: " + grade;
  }

}

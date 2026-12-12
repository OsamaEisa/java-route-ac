package assignments.library;

public class Teacher extends Member {

  private final String department;

  public Teacher(int id, String name, String department) {
    super(id, name, "Teacher", 5);
    this.department = (null == department) ? "" : department.trim();
  }

  public String getDepartment() {
    return department;
  }


  @Override
  public String getValidationError() {
    String error = super.getValidationError();
    if (null != error) return error;
    if (department.isEmpty()) return "Department must not be blank.";
    return null;
  }

  @Override
  public String getExtraDetail() {
    return "Department: " + department;
  }

}

package osama.assignments;

public class Student {

  private final int id;
  private String name;
  private double mathGrade;
  private double scienceGrade;

  private static int studentCount = 0;

  public static final String PASS = "PASS";
  private static final String FAIL = "FAIL";

  public Student(final int id, final String name) {
    this(id, name, 0.0, 0.0);
  }

  public Student(final int id, final String name, final double mathGrade, final double scienceGrade) {
    this.id = id;
    this.name = name;
    setMathGrade(mathGrade);
    setScienceGrade(scienceGrade);
    studentCount++;
  }

  public static int getStudentCount() {
      return studentCount;
  }

  public void setMathGrade(double mathGrade) {
    if (mathGrade < 0 || mathGrade > 100) {
      System.out.println("Invalid math grade");
      return;
    }
    this.mathGrade = mathGrade;
  }

  public void setScienceGrade(double scienceGrade) {
    if (scienceGrade < 0 || scienceGrade > 100) {
      System.out.println("Invalid science grade.");
      return;
    }
    this.scienceGrade = scienceGrade;
  }

  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public double getMathGrade() {
    return mathGrade;
  }

  public double getScienceGrade() {
    return scienceGrade;
  }

  public double getAverage() {
    return (mathGrade + scienceGrade) / 2.0;
  }

  public String getStatus() {
    return getAverage() >= 60 ? PASS : FAIL;
  }

  public void displayInfo() {
    System.out.println("Student Id: " + id + " , Name: " + name + " , Math Grade: " + mathGrade + " , Science Grade: " + scienceGrade + " , Average: " + getAverage() + " , Status: " + getStatus());
  }

}

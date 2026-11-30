package osama.lecture.oop1;

public class Dog extends Animal {

  private String power;

  public Dog(String name, String color, String power) {
    super(name, color);
    this.power = power;
  }

  public String getPower() {
    return power;
  }

  public void setPower(String power) {
    this.power = power;
  }

  @Override
  public void printData() {
    super.printData();
    System.out.println("The power is " + power);
  }
}

package osama.lecture.oop1;

public class Cat extends Animal {

  private int speed;

  public Cat(String name, String color, int speed) {
    super(name, color);
    this.speed = speed;
  }

  public int getSpeed() {
    return speed;
  }

  public void setSpeed(int speed) {
    this.speed = speed;
  }

  @Override
  public void printData () {
    super.printData();
    System.out.println("The speed is " + speed);
  }
}

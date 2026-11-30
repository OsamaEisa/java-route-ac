package osama.lecture.oop1;

import java.time.Year;

public class Animal {
  private String name;
  private String color;
  private int birthYear;

  private static int count = 0;

  public Animal() {}

  public Animal(String name, int birthYear) {
    this.name = name;
    this.birthYear = birthYear;
    count++;
  }

  public Animal(String name, String color) {
    this.name = name;
    this.color = color;
  }

  public static int getCount() {
    return count;
  }

  public String showAnimalInfo() {
    int age = calculateAge();
    return "The " + name + " has " + age + " years old.";
  }

  public String printAnimalInfo() {
    return "The " + name + " is " + color;
  }

  public void printData() {
    System.out.println("The " + name + "is " + color);
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setBirthYear(int birthYear) {
    if (birthYear > 2000) {
      this.birthYear = birthYear;
    }
  }

  private int calculateAge() {
    return Year.now().getValue() - birthYear;
  }

}

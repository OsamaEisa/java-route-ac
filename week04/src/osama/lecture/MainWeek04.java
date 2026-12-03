package osama.lecture;

import osama.lecture.oop1.Animal;
import osama.lecture.oop1.Cat;
import osama.lecture.oop1.Dog;

public class MainWeek04 {

  public static void main(String[] args) {

//    Animal cat = new Animal("Cat", "Black", 2020);
//    System.out.println(cat.showAnimalInfo());
//
//    Animal dog = new Animal("Dog", "Brown", 2018);
//    System.out.println(dog.showAnimalInfo());

//    Animal cat = new Animal();
//    cat.setName("Cat");
//    cat.setBirthYear(2020);
//    System.out.println(cat.showAnimalInfo());
//
//    Animal dog = new Animal();
//    dog.setName("Dog");
//    dog.setBirthYear(2018);
//    System.out.println(dog.showAnimalInfo());
//
//    Animal giraffe = new Animal();
//    giraffe.setName("Giraffe");
//    giraffe.setBirthYear(1999);
//    System.out.println(giraffe.showAnimalInfo()); // This will not set the birth year because it is less than 2000

//    final Animal cat = new Animal("Cat", 2020);
//    final Animal dog = new Animal("Dog", 2018);
//    final Animal giraffe = new Animal("Giraffe", 1999);

    // System.out.println("Total number of animals created: " + Animal.getCount());

    final Dog dog1 = new Dog("dog1", "white", "strong");

    final Cat cat1 = new Cat("cat1", "beig", 25);

    System.out.println(dog1.printAnimalInfo() + " and his power is " + dog1.getPower());

    System.out.println(cat1.printAnimalInfo() + " and has a speed of " + cat1.getSpeed());

    dog1.printData();
    cat1.printData();





    // System.out.println(new Animal("Lion", 2021));

  }

}

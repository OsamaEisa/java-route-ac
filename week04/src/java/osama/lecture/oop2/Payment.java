package osama.lecture.oop2;

public class Payment {

  private double amount;


  public Payment(double amount) {
    this.amount = amount;
  }

  public void pay() {
    System.out.println("processing your payment...");
  }

  public double getAmount() {
    return amount;
  }
}

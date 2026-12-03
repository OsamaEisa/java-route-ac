package osama.lecture.oop2;

public class DebitCardPayment extends Payment {


  public DebitCardPayment(double amount) {
    super(amount);
  }

  @Override
  public void pay() {
    super.pay();
    System.out.println("processing your payment using debit card.");
  }
}

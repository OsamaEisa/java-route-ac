package osama.lecture.oop2;

public class CreditCardPayment extends Payment {

  public CreditCardPayment(double amount) {
    super(amount);
  }

  @Override
  public void pay() {
    super.pay();
    System.out.println("processing your payment using credit card.");
  }
}

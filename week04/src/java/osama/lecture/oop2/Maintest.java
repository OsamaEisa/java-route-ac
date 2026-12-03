package osama.lecture.oop2;

import osama.lecture.oop2.service.PaymentService;

public class Maintest {


  public static void main(String[] args) {

    final PaymentService paymentService = new PaymentService();

    final CreditCardPayment creditCardPayment = new CreditCardPayment(1000);
    final DebitCardPayment debitCardPayment = new DebitCardPayment(500);

    paymentService.showYourPaymentDetails(creditCardPayment);
    System.out.println("**********");
    paymentService.showYourPaymentDetails(debitCardPayment);

  }

}

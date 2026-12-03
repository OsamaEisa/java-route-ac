package osama.lecture.oop2.service;

import osama.lecture.oop2.Payment;

public class PaymentService {

  public void showYourPaymentDetails(Payment p) {
      p.pay();
    System.out.println("Your Transaction amount is: " + p.getAmount());
  }

}

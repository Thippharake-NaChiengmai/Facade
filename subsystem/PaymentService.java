package subsystem;

import domain.PaymentInfo;

public class PaymentService {
    public PaymentResult authorize(PaymentInfo info, double amount) {
        System.out.println("Authorizing payment...");
        return new PaymentResult();
    }

    public PaymentResult capture(String paymentId, double amount) {
        System.out.println("Capturing payment...");
        return new PaymentResult();
    }

    public PaymentResult refund(String paymentId, double amount) {
        System.out.println("Refunding payment...");
        return new PaymentResult();
    }
}

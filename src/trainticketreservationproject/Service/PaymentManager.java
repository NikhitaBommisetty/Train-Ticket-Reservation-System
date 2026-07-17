package trainticketreservationproject.Service;

import trainticketreservationproject.Entity.Payment;

public class PaymentManager {
    public boolean processPayment(Payment payment) {
        // Display the amount to be paid
        System.out.println("Amount to be paid: $" + payment.getAmount());

        // Assuming payment success if the user clicks Enter
        System.out.print("Press Enter to confirm payment (any other key to cancel): ");
        String input = new java.util.Scanner(System.in).nextLine();
        if (input.trim().isEmpty()) {
            System.out.println("Payment processed successfully.");
            return true;
        } else {
            System.out.println("Payment canceled.");
            return false;
       }
    }
}
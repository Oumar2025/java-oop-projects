import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Create an ArrayList of Payment objects
        ArrayList<Payment> payments = new ArrayList<>();

        // Add different payment methods
        payments.add(new CreditCardPayment("1234-5678-9012-3456", "John Doe"));
        payments.add(new PayPalPayment("john.doe@example.com"));
        payments.add(new CryptoPayment("0x1a2b3c4d5e6f7g8h9i0j"));

        // Process all payments using a loop
        System.out.println("=== Processing All Payments ===\n");
        for (Payment payment : payments) {
            payment.processPayment(); // polymorphic call
        }
    }
}
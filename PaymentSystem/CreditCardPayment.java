public class CreditCardPayment extends Payment {
    private String cardNumber;
    private String cardHolder;

    public CreditCardPayment(String cardNumber, String cardHolder) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing credit card payment...");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Card Number: " + maskCardNumber(cardNumber));
        System.out.println("Payment confirmed via Credit Card.\n");
    }

    // Helper to mask card number for security
    private String maskCardNumber(String number) {
        if (number.length() <= 4)
            return "****";
        return "****-****-****-" + number.substring(number.length() - 4);
    }
}
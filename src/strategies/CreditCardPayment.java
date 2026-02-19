package strategies;

public class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Processing ₹" + amount +
                " via Credit Card ending with " +
                cardNumber.substring(cardNumber.length() - 4));
        return true;
    }
}

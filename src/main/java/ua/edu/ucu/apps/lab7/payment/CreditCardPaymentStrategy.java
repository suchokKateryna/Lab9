package ua.edu.ucu.apps.lab7.payment;

public class CreditCardPaymentStrategy implements Payment {
    private String cardNumber;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double price) {
        // Simulate payment processing
        return cardNumber != null && !cardNumber.isEmpty();
    }

    @Override
    public String getDescription() {
        return "Credit Card Payment";
    }

    public String getCardNumber() {
        return cardNumber;
    }
}

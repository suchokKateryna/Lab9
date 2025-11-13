package ua.edu.ucu.apps.lab7.payment;

public class PayPalPaymentStrategy implements Payment {
    private String email;

    public PayPalPaymentStrategy(String email) {
        this.email = email;
    }

    @Override
    public boolean pay(double price) {
        // Simulate payment processing
        return email != null && email.contains("@");
    }

    @Override
    public String getDescription() {
        return "PayPal Payment";
    }

    public String getEmail() {
        return email;
    }
}

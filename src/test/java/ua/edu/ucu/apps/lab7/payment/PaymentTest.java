package ua.edu.ucu.apps.lab7.payment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PaymentTest {

    @Test
    public void testCreditCardPaymentSuccess() {
        CreditCardPaymentStrategy payment = new CreditCardPaymentStrategy("1234-5678-9012-3456");
        assertTrue(payment.pay(100), "Payment should succeed with valid card");
    }

    @Test
    public void testCreditCardPaymentFailure() {
        CreditCardPaymentStrategy payment = new CreditCardPaymentStrategy("");
        assertFalse(payment.pay(100), "Payment should fail with empty card");
    }

    @Test
    public void testCreditCardPaymentDescription() {
        CreditCardPaymentStrategy payment = new CreditCardPaymentStrategy("1234-5678-9012-3456");
        assertEquals("Credit Card Payment", payment.getDescription());
    }

    @Test
    public void testPayPalPaymentSuccess() {
        PayPalPaymentStrategy payment = new PayPalPaymentStrategy("test@example.com");
        assertTrue(payment.pay(100), "Payment should succeed with valid email");
    }

    @Test
    public void testPayPalPaymentFailure() {
        PayPalPaymentStrategy payment = new PayPalPaymentStrategy("invalid-email");
        assertFalse(payment.pay(100), "Payment should fail with invalid email");
    }

    @Test
    public void testPayPalPaymentDescription() {
        PayPalPaymentStrategy payment = new PayPalPaymentStrategy("test@example.com");
        assertEquals("PayPal Payment", payment.getDescription());
    }

    @Test
    public void testCreditCardGetCardNumber() {
        String cardNumber = "1234-5678-9012-3456";
        CreditCardPaymentStrategy payment = new CreditCardPaymentStrategy(cardNumber);
        assertEquals(cardNumber, payment.getCardNumber());
    }

    @Test
    public void testPayPalGetEmail() {
        String email = "test@example.com";
        PayPalPaymentStrategy payment = new PayPalPaymentStrategy(email);
        assertEquals(email, payment.getEmail());
    }
}

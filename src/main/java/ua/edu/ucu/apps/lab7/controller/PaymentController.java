package ua.edu.ucu.apps.lab7.controller;

import org.springframework.web.bind.annotation.*;
import ua.edu.ucu.apps.lab7.payment.CreditCardPaymentStrategy;
import ua.edu.ucu.apps.lab7.payment.PayPalPaymentStrategy;
import ua.edu.ucu.apps.lab7.payment.Payment;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {
    
    @PostMapping("/credit-card")
    public String processCreditCard(@RequestParam String cardNumber, @RequestParam double amount) {
        Payment payment = new CreditCardPaymentStrategy(cardNumber);
        boolean success = payment.pay(amount);
        return success ? "Payment successful: " + payment.getDescription() : "Payment failed";
    }

    @PostMapping("/paypal")
    public String processPayPal(@RequestParam String email, @RequestParam double amount) {
        Payment payment = new PayPalPaymentStrategy(email);
        boolean success = payment.pay(amount);
        return success ? "Payment successful: " + payment.getDescription() : "Payment failed";
    }

    @GetMapping("/test-credit-card")
    public String testCreditCard() {
        Payment payment = new CreditCardPaymentStrategy("1234-5678-9012-3456");
        return "Testing: " + payment.getDescription() + " - Result: " + payment.pay(100);
    }

    @GetMapping("/test-paypal")
    public String testPayPal() {
        Payment payment = new PayPalPaymentStrategy("test@example.com");
        return "Testing: " + payment.getDescription() + " - Result: " + payment.pay(100);
    }
}

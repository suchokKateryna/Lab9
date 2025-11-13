package ua.edu.ucu.apps.lab7.order;

import ua.edu.ucu.apps.lab7.delivery.Delivery;
import ua.edu.ucu.apps.lab7.payment.Payment;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Item> items;
    private Payment payment;
    private Delivery delivery;

    public Order() {
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        if (item != null) {
            items.add(item);
        }
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public double calculateTotalPrice() {
        double total = items.stream()
                .mapToDouble(Item::getPrice)
                .sum();
        if (delivery != null) {
            total += delivery.delivery(total);
        }
        return total;
    }

    public boolean processOrder() {
        if (payment == null) {
            return false;
        }
        double totalPrice = calculateTotalPrice();
        return payment.pay(totalPrice);
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void setDelivery(Delivery delivery) {
        this.delivery = delivery;
    }

    public List<Item> getItems() {
        return new ArrayList<>(items);
    }

    public int getSize() {
        return items.size();
    }
}

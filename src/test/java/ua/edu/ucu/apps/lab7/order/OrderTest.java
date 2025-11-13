package ua.edu.ucu.apps.lab7.order;

import org.junit.jupiter.api.Test;
import ua.edu.ucu.apps.lab7.delivery.PostDeliveryStrategy;
import ua.edu.ucu.apps.lab7.delivery.DHLDeliveryStrategy;
import ua.edu.ucu.apps.lab7.payment.CreditCardPaymentStrategy;
import ua.edu.ucu.apps.lab7.payment.PayPalPaymentStrategy;
import ua.edu.ucu.flower.store.Flower;
import ua.edu.ucu.flower.store.FlowerColor;
import ua.edu.ucu.flower.store.FlowerType;

import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @Test
    public void testOrderCreation() {
        Order order = new Order();
        assertNotNull(order);
        assertEquals(0, order.getSize());
    }

    @Test
    public void testAddItem() {
        Order order = new Order();
        FlowerItem item = new FlowerItem(new Flower(FlowerType.ROSE, FlowerColor.RED, 10, 100));
        order.addItem(item);
        assertEquals(1, order.getSize());
    }

    @Test
    public void testAddMultipleItems() {
        Order order = new Order();
        order.addItem(new FlowerItem(new Flower(FlowerType.ROSE, FlowerColor.RED, 10, 100)));
        order.addItem(new FlowerItem(new Flower(FlowerType.CHAMOMILE, FlowerColor.WHITE, 5, 50)));
        assertEquals(2, order.getSize());
    }

    @Test
    public void testRemoveItem() {
        Order order = new Order();
        FlowerItem item = new FlowerItem(new Flower(FlowerType.ROSE, FlowerColor.RED, 10, 100));
        order.addItem(item);
        order.removeItem(item);
        assertEquals(0, order.getSize());
    }

    @Test
    public void testCalculateTotalWithoutDelivery() {
        Order order = new Order();
        order.addItem(new FlowerItem(new Flower(FlowerType.ROSE, FlowerColor.RED, 10, 100)));
        order.addItem(new FlowerItem(new Flower(FlowerType.CHAMOMILE, FlowerColor.WHITE, 5, 50)));
        assertEquals(150, order.calculateTotalPrice());
    }

    @Test
    public void testCalculateTotalWithPostDelivery() {
        Order order = new Order();
        order.addItem(new FlowerItem(new Flower(FlowerType.ROSE, FlowerColor.RED, 10, 100)));
        order.setDelivery(new PostDeliveryStrategy());
        // 100 + 100 delivery = 200
        assertEquals(200, order.calculateTotalPrice());
    }

    @Test
    public void testCalculateTotalWithFreePostDelivery() {
        Order order = new Order();
        order.addItem(new FlowerItem(new Flower(FlowerType.ROSE, FlowerColor.RED, 10, 1000)));
        order.setDelivery(new PostDeliveryStrategy());
        // 1000 + 0 delivery = 1000
        assertEquals(1000, order.calculateTotalPrice());
    }

    @Test
    public void testCalculateTotalWithDHLDelivery() {
        Order order = new Order();
        order.addItem(new FlowerItem(new Flower(FlowerType.ROSE, FlowerColor.RED, 10, 100)));
        order.setDelivery(new DHLDeliveryStrategy());
        // 100 + 50 delivery = 150
        assertEquals(150, order.calculateTotalPrice());
    }

    @Test
    public void testProcessOrderWithPayment() {
        Order order = new Order();
        order.addItem(new FlowerItem(new Flower(FlowerType.ROSE, FlowerColor.RED, 10, 100)));
        order.setPayment(new CreditCardPaymentStrategy("1234-5678-9012-3456"));
        assertTrue(order.processOrder());
    }

    @Test
    public void testProcessOrderWithoutPayment() {
        Order order = new Order();
        order.addItem(new FlowerItem(new Flower(FlowerType.ROSE, FlowerColor.RED, 10, 100)));
        assertFalse(order.processOrder());
    }

    @Test
    public void testGetItemsReturnsCopy() {
        Order order = new Order();
        order.addItem(new FlowerItem(new Flower(FlowerType.ROSE, FlowerColor.RED, 10, 100)));
        assertEquals(1, order.getItems().size());
        order.getItems().clear();
        assertEquals(1, order.getSize(), "Original list should not be affected");
    }
}

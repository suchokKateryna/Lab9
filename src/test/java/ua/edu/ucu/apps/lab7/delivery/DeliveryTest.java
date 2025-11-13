package ua.edu.ucu.apps.lab7.delivery;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DeliveryTest {

    @Test
    public void testPostDeliveryFreeDelivery() {
        PostDeliveryStrategy delivery = new PostDeliveryStrategy();
        double cost = delivery.delivery(1000);
        assertEquals(0, cost, "Free delivery for orders >= 1000");
    }

    @Test
    public void testPostDeliveryCharged() {
        PostDeliveryStrategy delivery = new PostDeliveryStrategy();
        double cost = delivery.delivery(500);
        assertEquals(100, cost, "Should charge 100 for orders < 1000");
    }

    @Test
    public void testDHLDeliveryFreeDelivery() {
        DHLDeliveryStrategy delivery = new DHLDeliveryStrategy();
        double cost = delivery.delivery(500);
        assertEquals(0, cost, "Free delivery for orders >= 500");
    }

    @Test
    public void testDHLDeliveryCharged() {
        DHLDeliveryStrategy delivery = new DHLDeliveryStrategy();
        double cost = delivery.delivery(300);
        assertEquals(50, cost, "Should charge 50 for orders < 500");
    }

    @Test
    public void testPostDeliveryBoundary() {
        PostDeliveryStrategy delivery = new PostDeliveryStrategy();
        double cost999 = delivery.delivery(999);
        double cost1000 = delivery.delivery(1000);
        assertEquals(100, cost999, "999 should be charged");
        assertEquals(0, cost1000, "1000 should be free");
    }

    @Test
    public void testDHLDeliveryBoundary() {
        DHLDeliveryStrategy delivery = new DHLDeliveryStrategy();
        double cost499 = delivery.delivery(499);
        double cost500 = delivery.delivery(500);
        assertEquals(50, cost499, "499 should be charged");
        assertEquals(0, cost500, "500 should be free");
    }
}

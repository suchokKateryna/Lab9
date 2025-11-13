package ua.edu.ucu.apps.lab7.controller;

import org.springframework.web.bind.annotation.*;
import ua.edu.ucu.apps.lab7.delivery.DHLDeliveryStrategy;
import ua.edu.ucu.apps.lab7.delivery.PostDeliveryStrategy;

@RestController
@RequestMapping("/api/delivery")
public class DeliveryController {
    
    @GetMapping("/post")
    public String calculatePostDelivery(@RequestParam double orderPrice) {
        PostDeliveryStrategy delivery = new PostDeliveryStrategy();
        double cost = delivery.delivery(orderPrice);
        return "Post delivery cost for order $" + orderPrice + ": $" + cost;
    }

    @GetMapping("/dhl")
    public String calculateDHLDelivery(@RequestParam double orderPrice) {
        DHLDeliveryStrategy delivery = new DHLDeliveryStrategy();
        double cost = delivery.delivery(orderPrice);
        return "DHL delivery cost for order $" + orderPrice + ": $" + cost;
    }

    @GetMapping("/test-post")
    public String testPostDelivery() {
        PostDeliveryStrategy delivery = new PostDeliveryStrategy();
        double costSmall = delivery.delivery(500);
        double costLarge = delivery.delivery(1500);
        return "Post Delivery - Small order (500): $" + costSmall + ", Large order (1500): $" + costLarge;
    }

    @GetMapping("/test-dhl")
    public String testDHLDelivery() {
        DHLDeliveryStrategy delivery = new DHLDeliveryStrategy();
        double costSmall = delivery.delivery(300);
        double costLarge = delivery.delivery(600);
        return "DHL Delivery - Small order (300): $" + costSmall + ", Large order (600): $" + costLarge;
    }
}

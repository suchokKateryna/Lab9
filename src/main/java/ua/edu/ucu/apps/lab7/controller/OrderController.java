package ua.edu.ucu.apps.lab7.controller;

import org.springframework.web.bind.annotation.*;
import ua.edu.ucu.apps.lab7.order.FlowerItem;
import ua.edu.ucu.apps.lab7.order.Item;
import ua.edu.ucu.apps.lab7.order.Order;
import ua.edu.ucu.flower.store.Flower;
import ua.edu.ucu.flower.store.FlowerColor;
import ua.edu.ucu.flower.store.FlowerType;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    
    @PostMapping("/create")
    public Order createOrder() {
        return new Order();
    }

    @PostMapping("/{orderId}/add-item")
    public Order addItem(@PathVariable String orderId, @RequestBody Flower flower) {
        Order order = new Order();
        order.addItem(new FlowerItem(flower));
        return order;
    }

    @GetMapping("/{orderId}/total")
    public double getTotalPrice(@PathVariable String orderId, @RequestParam(required = false) String delivery) {
        Order order = new Order();
        order.addItem(new FlowerItem(new Flower(FlowerType.ROSE, FlowerColor.RED, 10, 100)));
        
        if ("dhl".equals(delivery)) {
            order.setDelivery(new ua.edu.ucu.apps.lab7.delivery.DHLDeliveryStrategy());
        } else {
            order.setDelivery(new ua.edu.ucu.apps.lab7.delivery.PostDeliveryStrategy());
        }
        
        return order.calculateTotalPrice();
    }

    @GetMapping("/{orderId}/items")
    public List<String> getItems(@PathVariable String orderId) {
        Order order = new Order();
        order.addItem(new FlowerItem(new Flower(FlowerType.ROSE, FlowerColor.RED, 10, 100)));
        return order.getItems().stream()
                .map(Item::getDescription)
                .collect(Collectors.toList());
    }
}

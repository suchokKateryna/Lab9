package ua.edu.ucu.apps.lab7.delivery;

public class DHLDeliveryStrategy implements Delivery {
    
    @Override
    public double delivery(double orderPrice) {
        if (orderPrice >= 500) {
            return 0;
        } else {
            return 50;
        }
    }
}

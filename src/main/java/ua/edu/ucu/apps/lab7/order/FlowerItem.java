package ua.edu.ucu.apps.lab7.order;

import ua.edu.ucu.flower.store.Flower;

public class FlowerItem implements Item {
    private Flower flower;

    public FlowerItem(Flower flower) {
        this.flower = flower;
    }

    @Override
    public double getPrice() {
        return flower != null ? flower.getPrice() : 0;
    }

    @Override
    public String getDescription() {
        if (flower == null) {
            return "Empty flower";
        }
        return flower.getFlowerType() + " - " + flower.getColor() + " - $" + flower.getPrice();
    }

    public Flower getFlower() {
        return flower;
    }
}

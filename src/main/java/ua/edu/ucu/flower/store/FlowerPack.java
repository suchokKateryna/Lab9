package ua.edu.ucu.flower.store;

public class FlowerPack {
    private Flower flower;
    private int amount;

    public FlowerPack() {

    }

    public FlowerPack(Flower flower, int amount) {
        this.flower = flower;
        this.amount = amount;
    }

    public Flower getFlower() {
        return flower;
    }

    public void setFlower(Flower flower) {
        this.flower = flower;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public double getPrice() {
        if (flower == null) {
            return 0.0;
        }
        return flower.getPrice() * amount;
    }
}

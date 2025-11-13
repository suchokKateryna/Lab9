package ua.edu.ucu.flower.store;

import java.util.ArrayList;
import java.util.List;

public class FlowerBucket {
    private List<FlowerPack> flowerPacks;

    public FlowerBucket() {
        this.flowerPacks = new ArrayList<>();
    }

    public FlowerBucket(List<FlowerPack> flowerPacks) {
        this.flowerPacks = flowerPacks != null ? new ArrayList<>(flowerPacks) : new ArrayList<>();
    }

    public List<FlowerPack> getFlowerPacks() {
        return flowerPacks;
    }

    public void setFlowerPacks(List<FlowerPack> flowerPacks) {
        this.flowerPacks = flowerPacks != null ? new ArrayList<>(flowerPacks) : new ArrayList<>();
    }

    public void addFlowerPack(FlowerPack flowerPack) {
        if (flowerPack != null) {
            flowerPacks.add(flowerPack);
        }
    }
    
    public void add(FlowerPack flowerPack) {
        addFlowerPack(flowerPack);
    }

    public double getPrice() {
        return flowerPacks.stream()
                .mapToDouble(FlowerPack::getPrice)
                .sum();
    }

    public int getTotalFlowers() {
        return flowerPacks.stream()
                .mapToInt(FlowerPack::getAmount)
                .sum();
    }
}

package ua.edu.ucu.flower.store;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Store {
    private List<Flower> flowers;

    public Store() {
        this.flowers = new ArrayList<>();
    }

    public Store(List<Flower> flowers) {
        this.flowers = flowers != null ? new ArrayList<>(flowers) : new ArrayList<>();
    }

    public List<Flower> getFlowers() {
        return flowers;
    }

    public void setFlowers(List<Flower> flowers) {
        this.flowers = flowers != null ? new ArrayList<>(flowers) : new ArrayList<>();
    }

    public void addFlower(Flower flower) {
        if (flower != null) {
            flowers.add(flower);
        }
    }

    public List<Flower> search(FlowerType flowerType) {
        return flowers.stream()
                .filter(flower -> flower.getFlowerType() == flowerType)
                .collect(Collectors.toList());
    }

    public List<Flower> search(FlowerColor color) {
        return flowers.stream()
                .filter(flower -> flower.getColor().equals(color.toString()))
                .collect(Collectors.toList());
    }

    public List<Flower> search(double minPrice, double maxPrice) {
        return flowers.stream()
                .filter(flower -> flower.getPrice() >= minPrice && flower.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    public List<Flower> search(FlowerType flowerType, FlowerColor color) {
        return flowers.stream()
                .filter(flower -> flower.getFlowerType() == flowerType 
                        && flower.getColor().equals(color.toString()))
                .collect(Collectors.toList());
    }

    public List<Flower> search(FlowerType flowerType, double minPrice, double maxPrice) {
        return flowers.stream()
                .filter(flower -> flower.getFlowerType() == flowerType 
                        && flower.getPrice() >= minPrice && flower.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    public List<Flower> getAllFlowers() {
        return new ArrayList<>(flowers);
    }
}
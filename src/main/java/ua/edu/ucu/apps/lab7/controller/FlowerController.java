package ua.edu.ucu.apps.lab7.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import ua.edu.ucu.flower.store.Flower;
import ua.edu.ucu.flower.store.FlowerColor;
import ua.edu.ucu.flower.store.FlowerType;

@RestController
@RequestMapping("/api/flower")
public class FlowerController {
    @GetMapping
    public List<Flower> getFlowers(){
        return List.of(
            new Flower(FlowerType.CHAMOMILE, FlowerColor.RED, 100, 10)
        );
    }
}

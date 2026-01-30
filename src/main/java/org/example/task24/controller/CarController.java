package org.example.task24.controller;

import org.example.task24.dto.CarDTO;
import org.example.task24.entity.Car;
import org.example.task24.service.CarService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    public List<Car> getAll() {
        return carService.getAll();
    }

    @GetMapping("/{id}")
    public Car getById(@PathVariable Long id) {
        return carService.getById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));
    }

    @PostMapping
    public Car create(@Valid @RequestBody CarDTO carDTO) {
        return carService.create(carDTO.getLicensePlate(), carDTO.getModelId());
    }

    @PutMapping("/{id}")
    public Car update(@PathVariable Long id, @Valid @RequestBody CarDTO carDTO) {
        return carService.update(id, carDTO.getLicensePlate(), carDTO.getModelId());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        carService.delete(id);
    }
}

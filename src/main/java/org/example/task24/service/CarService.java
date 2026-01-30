package org.example.task24.service;

import org.example.task24.entity.Car;
import org.example.task24.entity.Model;
import org.example.task24.repository.CarRepository;
import org.example.task24.repository.ModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarService {

    private final CarRepository carRepository;
    private final ModelRepository modelRepository;

    public CarService(CarRepository carRepository, ModelRepository modelRepository) {
        this.carRepository = carRepository;
        this.modelRepository = modelRepository;
    }

    public List<Car> getAll() {
        return carRepository.findAll();
    }

    public Optional<Car> getById(Long id) {
        return carRepository.findById(id);
    }

    public Car create(String licensePlate, Long modelId) {
        Model model = modelRepository.findById(modelId)
                .orElseThrow(() -> new RuntimeException("Model not found"));
        Car car = new Car();
        car.setLicensePlate(licensePlate);
        car.setModel(model);
        return carRepository.save(car);
    }

    public Car update(Long id, String licensePlate, Long modelId) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));
        Model model = modelRepository.findById(modelId)
                .orElseThrow(() -> new RuntimeException("Model not found"));
        car.setLicensePlate(licensePlate);
        car.setModel(model);
        return carRepository.save(car);
    }

    public void delete(Long id) {
        carRepository.deleteById(id);
    }
}


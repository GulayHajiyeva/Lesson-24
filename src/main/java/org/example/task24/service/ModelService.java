package org.example.task24.service;


import org.example.task24.entity.Brand;
import org.example.task24.entity.Model;
import org.example.task24.repository.BrandRepository;
import org.example.task24.repository.ModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ModelService {

    private final ModelRepository modelRepository;
    private final BrandRepository brandRepository;

    public ModelService(ModelRepository modelRepository, BrandRepository brandRepository) {
        this.modelRepository = modelRepository;
        this.brandRepository = brandRepository;
    }

    public List<Model> getAll() {
        return modelRepository.findAll();
    }

    public Optional<Model> getById(Long id) {
        return modelRepository.findById(id);
    }

    public Model create(String name, Long brandId) {
        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new RuntimeException("Brand not found"));
        Model model = new Model();
        model.setName(name);
        model.setBrand(brand);
        return modelRepository.save(model);
    }

    public Model update(Long id, String name, Long brandId) {
        Model model = modelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Model not found"));
        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new RuntimeException("Brand not found"));
        model.setName(name);
        model.setBrand(brand);
        return modelRepository.save(model);
    }

    public void delete(Long id) {
        modelRepository.deleteById(id);
    }
}


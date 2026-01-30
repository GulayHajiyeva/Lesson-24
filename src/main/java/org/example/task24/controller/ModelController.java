package org.example.task24.controller;


import org.example.task24.dto.ModelDTO;
import org.example.task24.entity.Model;
import org.example.task24.service.ModelService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/models")
public class ModelController {

    private final ModelService modelService;

    public ModelController(ModelService modelService) {
        this.modelService = modelService;
    }

    @GetMapping
    public List<Model> getAll() {
        return modelService.getAll();
    }

    @GetMapping("/{id}")
    public Model getById(@PathVariable Long id) {
        return modelService.getById(id)
                .orElseThrow(() -> new RuntimeException("Model not found"));
    }

    @PostMapping
    public Model create(@Valid @RequestBody ModelDTO modelDTO) {
        return modelService.create(modelDTO.getName(), modelDTO.getBrandId());
    }

    @PutMapping("/{id}")
    public Model update(@PathVariable Long id, @Valid @RequestBody ModelDTO modelDTO) {
        return modelService.update(id, modelDTO.getName(), modelDTO.getBrandId());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        modelService.delete(id);
    }
}


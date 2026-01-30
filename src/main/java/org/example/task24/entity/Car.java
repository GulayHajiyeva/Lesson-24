package org.example.task24.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "License plate is required")
    private String licensePlate;

    @ManyToOne
    @JoinColumn(name = "model_id", nullable = false)
    @NotNull(message = "Model is required")
    private Model model;

}


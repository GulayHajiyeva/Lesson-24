package org.example.task24.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CarDTO {

    @NotBlank(message = "License plate is required")
    private String licensePlate;

    @NotNull(message = "Model ID is required")
    private Long modelId;


}


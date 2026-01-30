package org.example.task24.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ModelDTO {

    @NotBlank(message = "Model name is required")
    private String name;

    @NotNull(message = "Brand ID is required")
    private Long brandId;

}


package org.example.task24.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BrandDTO {

    @NotBlank(message = "Brand name is required")
    private String name;

}


package br.com.rodneybarreto.products.domain.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record ProductRequest(
        @NotBlank(message = "Name is required")
        String name
) { }

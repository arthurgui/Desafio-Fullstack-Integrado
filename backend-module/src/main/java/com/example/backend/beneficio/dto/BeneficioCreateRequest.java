package com.example.backend.beneficio.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record BeneficioCreateRequest(
        @NotBlank String nome,
        String descricao,
        @NotNull @DecimalMin(value = "0.00", inclusive = true) BigDecimal valor,
        Boolean ativo
) {
}

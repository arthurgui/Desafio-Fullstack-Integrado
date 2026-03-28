package com.example.backend.beneficio.dto;

import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;

public record BeneficioUpdateRequest(
        String nome,
        String descricao,
        @DecimalMin(value = "0.00", inclusive = true) BigDecimal valor,
        Boolean ativo
) {
}

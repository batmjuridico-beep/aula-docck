package org.minsait.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.math.BigDecimal;

public record ProdutoRequestDTO(

    @NotBlank
    @Schema(example = "Notebook")
    String nome,

    @NotNull
    @Positive
    @Schema(example = "2500.00")
    BigDecimal preco,

    @NotNull
    @PositiveOrZero
    @Schema(example = "10")
    Integer quantidade

) {
}
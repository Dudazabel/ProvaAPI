package com.weg.provaapi.MariaEduardaZabel.dto.produto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProdutoRequestDTO(
    @NotBlank
    String nome,
    @NotBlank
    String descricao,
    @NotNull
    BigDecimal preco,
    Local
    @NotNull
    Long categoriaId
) {

}

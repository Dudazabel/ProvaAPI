package com.weg.provaapi.MariaEduardaZabel.dto.produto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProdutoRequestDTO(
    @NotBlank
    String nome,
    @NotBlank
    String descricao,
    @NotNull
    BigDecimal preco,
    LocalDate dataCadastro,
    @NotNull
    Long categoriaId
) {

}

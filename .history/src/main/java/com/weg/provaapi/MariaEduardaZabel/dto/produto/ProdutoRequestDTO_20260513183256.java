package com.weg.provaapi.MariaEduardaZabel.dto.produto;

import jakarta.validation.constraints.NotBlank;

public record ProdutoRequestDTO(
    @NotBlank
    String nome,
    @NotBlank
    String descricao,
    @
) {

}

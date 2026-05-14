package com.weg.provaapi.MariaEduardaZabel.dto.categoria;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequestDTO(
    @NotBlank
    String nome
) {

}

package com.weg.provaapi.MariaEduardaZabel.dto.produto;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.cglib.core.Local;

public record ProdutoResponseDTO(
    Long id,
    String nome,
    String descricao,
    BigDecimal preco,
    LocalDate dataCadastro
) {

}

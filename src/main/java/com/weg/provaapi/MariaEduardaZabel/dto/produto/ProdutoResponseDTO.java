package com.weg.provaapi.MariaEduardaZabel.dto.produto;

import java.math.BigDecimal;
import java.time.LocalDate;


public record ProdutoResponseDTO(
    Long id,
    String nome,
    String descricao,
    BigDecimal preco,
    LocalDate dataCadastro
) {

}

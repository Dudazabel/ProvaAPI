package com.weg.provaapi.MariaEduardaZabel.dto.produto;

import java.math.BigDecimal;

public record ProdutoResponseDTO(
    Long id,
    String nome,
    String descricao,
    BigDecimal preco,
    Long cate
) {

}

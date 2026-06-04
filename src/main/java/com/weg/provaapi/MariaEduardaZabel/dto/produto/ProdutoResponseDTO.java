package com.weg.provaapi.MariaEduardaZabel.dto.produto;

import com.weg.provaapi.MariaEduardaZabel.dto.categoria.CategoriaResponseDTO;

import java.math.BigDecimal;
import java.time.LocalDate;


public record ProdutoResponseDTO(
    Long id,
    String nome,
    String descricao,
    BigDecimal preco,
    LocalDate dataCadastro,
    CategoriaResponseDTO categoria
) {

}

package com.weg.provaapi.MariaEduardaZabel.dto.produto;

import com.weg.provaapi.MariaEduardaZabel.model.Categoria;
import com.weg.provaapi.MariaEduardaZabel.model.Produto;

public record ProdutoCategoriaResponseDTO(
    Produto produto,
    Categoria categoria
) {

}

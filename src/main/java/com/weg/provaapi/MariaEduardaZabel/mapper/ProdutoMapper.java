package com.weg.provaapi.MariaEduardaZabel.mapper;

import java.util.List;

import com.weg.provaapi.MariaEduardaZabel.dto.categoria.CategoriaResponseDTO;
import com.weg.provaapi.MariaEduardaZabel.model.Categoria;
import org.springframework.stereotype.Component;

import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoRequestDTO;
import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoResponseDTO;
import com.weg.provaapi.MariaEduardaZabel.model.Produto;

@Component
public class ProdutoMapper {

    public Produto toEntity(ProdutoRequestDTO produto){
        return new Produto(
            produto.nome(), 
            produto.descricao(), 
            produto.preco(), 
            new Categoria(produto.categoriaId()));
    }

    public ProdutoResponseDTO toDTO(Produto produto){
        return new ProdutoResponseDTO(
            produto.getId(), 
            produto.getNome(), 
            produto.getDescricao(), 
            produto.getPreco(), 
            produto.getDataCadastro(),
            new CategoriaResponseDTO(produto.getCategoria().getId(), produto.getCategoria().getNome()));
    }

    public List<ProdutoResponseDTO> toDTOList(List<Produto> produtos){
        return produtos.stream()
                       .map(this::toDTO)
                       .toList();
    }

}

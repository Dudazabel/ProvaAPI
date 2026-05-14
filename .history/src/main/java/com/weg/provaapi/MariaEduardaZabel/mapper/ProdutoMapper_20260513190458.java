package com.weg.provaapi.MariaEduardaZabel.mapper;

import java.util.List;

import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoRequestDTO;
import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoResponseDTO;
import com.weg.provaapi.MariaEduardaZabel.model.Produto;

@Co
public class ProdutoMapper {

    public Produto toEntity(ProdutoRequestDTO produto){
        return new Produto(
            produto.nome(), 
            produto.descricao(), 
            produto.preco(), 
            produto.dataCadastro());
    }

    public ProdutoResponseDTO toDTO(Produto produto){
        return new ProdutoResponseDTO(
            produto.getId(), 
            produto.getNome(), 
            produto.getDescricao(), 
            produto.getPreco(), 
            produto.getDataCadastro());
    }

    public List<ProdutoResponseDTO> toDTOList(List<Produto> produtos){
        return produtos.stream()
                       .map(this::toDTO)
                       .toList();
    }

}

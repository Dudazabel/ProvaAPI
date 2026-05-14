package com.weg.provaapi.MariaEduardaZabel.service;

import org.springframework.stereotype.Service;

import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoRequestDTO;
import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoResponseDTO;
import com.weg.provaapi.MariaEduardaZabel.mapper.ProdutoMapper;
import com.weg.provaapi.MariaEduardaZabel.model.Categoria;
import com.weg.provaapi.MariaEduardaZabel.model.Produto;
import com.weg.provaapi.MariaEduardaZabel.repositoy.CategoriaRepository;
import com.weg.provaapi.MariaEduardaZabel.repositoy.ProdutoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class ProdutoSerice {

    private final ProdutoRepository repository;
    private final CategoriaRepository categoriaRepository;
    private final ProdutoMapper mapper;

    public ProdutoResponseDTO cadastrarProduto(ProdutoRequestDTO produto){
        Long id = produto.categoriaId();
        Categoria categoria = categoriaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Categoria não existe!"));

        Produto produtoSalvo = mapper.toEntity(produto);
        return mapper.toDTO(repository.save(produtoSalvo));
    }
}

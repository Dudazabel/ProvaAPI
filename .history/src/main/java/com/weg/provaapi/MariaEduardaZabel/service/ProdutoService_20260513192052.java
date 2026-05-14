package com.weg.provaapi.MariaEduardaZabel.service;

import org.springframework.stereotype.Service;

import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoRequestDTO;
import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoResponseDTO;
import com.weg.provaapi.MariaEduardaZabel.mapper.ProdutoMapper;
import com.weg.provaapi.MariaEduardaZabel.model.Categoria;
import com.weg.provaapi.MariaEduardaZabel.repositoy.CategoriaRepository;
import com.weg.provaapi.MariaEduardaZabel.repositoy.ProdutoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public interface ProdutoService {

    private static final ProdutoRepository repository;
    private static final CategoriaRepository categoriaRepository;
    private static final ProdutoMapper mapper;

    public ProdutoResponseDTO cadastrarProduto(ProdutoRequestDTO produto){
        Categoria categoria = categoriaRepository.findById(produto.categoriaId())
            .orElseThrow(() -> new RuntimeException("Categoria não existe!"));

        Produto produtoSalvo = mapper.toEntity(produto);
        return mapper.toDTO(repository.save(produtoSalvo));
    }

}

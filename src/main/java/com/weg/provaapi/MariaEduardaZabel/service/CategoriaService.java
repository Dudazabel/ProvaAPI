package com.weg.provaapi.MariaEduardaZabel.service;

import java.util.List;

import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoResponseDTO;
import com.weg.provaapi.MariaEduardaZabel.mapper.ProdutoMapper;
import org.springframework.stereotype.Service;

import com.weg.provaapi.MariaEduardaZabel.dto.categoria.CategoriaRequestDTO;
import com.weg.provaapi.MariaEduardaZabel.dto.categoria.CategoriaResponseDTO;
import com.weg.provaapi.MariaEduardaZabel.mapper.CategoriaMapper;
import com.weg.provaapi.MariaEduardaZabel.model.Categoria;
import com.weg.provaapi.MariaEduardaZabel.repositoy.CategoriaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository repository;
    private final CategoriaMapper mapper;
    private final ProdutoMapper produtoMapper;

    public CategoriaResponseDTO cadastrarCategoria(CategoriaRequestDTO categoria){
        Categoria categoriaSalva = mapper.toEntity(categoria);
        return mapper.toDTO(repository.save(categoriaSalva));
    }

    public List<CategoriaResponseDTO> listarCategoria(){
        return mapper.toDTOList(repository.findAll());
    }

    public CategoriaResponseDTO buscarCategoria(Long id){
        return mapper.toDTO(repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Categoria não encontrada!")));
    }

    public List<ProdutoResponseDTO> buscarProdutoPorCategoria(Long idCategoria){
        return produtoMapper.toDTOList(repository.buscarProdutosPorCategoria(idCategoria));
    }

    public CategoriaResponseDTO atualizarCategoria(Long id, CategoriaRequestDTO categoria){
        Categoria categoriaSalva = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Categoria não encontrada!"));
        
        categoriaSalva.setNome(categoria.nome());

        return mapper.toDTO(repository.save(categoriaSalva));
    }

    public void deletarCategoria(Long id){
        repository.deleteById(id);
    }
}

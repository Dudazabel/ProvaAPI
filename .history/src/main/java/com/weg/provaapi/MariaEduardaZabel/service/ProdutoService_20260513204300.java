package com.weg.provaapi.MariaEduardaZabel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoRequestDTO;
import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoResponseDTO;
import com.weg.provaapi.MariaEduardaZabel.mapper.ProdutoMapper;
import com.weg.provaapi.MariaEduardaZabel.model.Categoria;
import com.weg.provaapi.MariaEduardaZabel.model.Produto;
import com.weg.provaapi.MariaEduardaZabel.projection.RelatorioSimplificado;
import com.weg.provaapi.MariaEduardaZabel.repositoy.CategoriaRepository;
import com.weg.provaapi.MariaEduardaZabel.repositoy.ProdutoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository repository;
    private final CategoriaRepository categoriaRepository;
    private final ProdutoMapper mapper;

    public ProdutoResponseDTO cadastrarProduto(ProdutoRequestDTO produto){

        Categoria categoria = categoriaRepository.findById(produto.categoriaId())
            .orElseThrow(() -> new RuntimeException("Categoria não existe!"));

        Produto produtoSalvo = mapper.toEntity(produto);
        produtoSalvo.setCategoria(categoria);
        return mapper.toDTO(repository.save(produtoSalvo));
    }

    public ProdutoResponseDTO buscarProdutoPorId(Long id){
        return mapper.toDTO(repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto não encontrado!")));
    }

    public List<ProdutoResponseDTO> listarProdutos(){
        return mapper.toDTOList(repository.findAll());
    }

    public List<RelatorioSimplificado> buscarRelatorioProdutoECategoria(){
        return repository.buscarRelatorio();
    }

    public List<ProdutoResponseDTO> buscarProdutoPorCategoria(Long idCategoria){
        return mapper.toDTOList(repository.buscarProdutosPorCategoria(idCategoria));
    }

    public ProdutoResponseDTO atualizarProdutos(Long id, ProdutoRequestDTO produto){
        Produto produtoSalvo = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto não encontrado!"));

        Categoria categoria = categoriaRepository.findById(produto.categoriaId())
            .orElseThrow(() -> new RuntimeException("Categoia não encontrada!"));

        produtoSalvo.setNome(produto.nome());
        produtoSalvo.setDescricao(produto.descricao());
        produtoSalvo.setPreco(produto.preco());
        produtoSalvo.setCategoria(categoria);

        return mapper.toDTO(repository.save(produtoSalvo));
    }

    public void deletarProduto(Long id){
        repository.deleteById(id);
    }
}

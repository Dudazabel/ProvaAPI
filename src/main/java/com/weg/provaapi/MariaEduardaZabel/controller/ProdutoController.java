package com.weg.provaapi.MariaEduardaZabel.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoRequestDTO;
import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoResponseDTO;
import com.weg.provaapi.MariaEduardaZabel.projection.RelatorioSimplificado;
import com.weg.provaapi.MariaEduardaZabel.service.ProdutoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/produto")
public class ProdutoController {

    private final ProdutoService service;

    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> cadastrarProduto(@Valid @RequestBody ProdutoRequestDTO produto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrarProduto(produto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> buscarProdutoPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarProdutoPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> listarProdutos(){
        return ResponseEntity.ok(service.listarProdutos());
    }

    @GetMapping("/categoria/{id}")
    public ResponseEntity<List<ProdutoResponseDTO>> buscarPorCategoria(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarProdutoPorCategoria(id));
    }

    @GetMapping("/relatorio")
    public ResponseEntity<List<RelatorioSimplificado>> buscarRelatorioSimplificado(){
        return ResponseEntity.ok(service.buscarRelatorioProdutoECategoria());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> atualizarProduto(@Valid @PathVariable Long id, @RequestBody ProdutoRequestDTO produto){
        return ResponseEntity.ok(service.atualizarProdutos(id, produto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id){
        service.deletarProduto(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}

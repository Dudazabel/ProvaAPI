package com.weg.provaapi.MariaEduardaZabel.controller;

import java.util.List;

import com.weg.provaapi.MariaEduardaZabel.dto.produto.ProdutoResponseDTO;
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

import com.weg.provaapi.MariaEduardaZabel.dto.categoria.CategoriaRequestDTO;
import com.weg.provaapi.MariaEduardaZabel.dto.categoria.CategoriaResponseDTO;
import com.weg.provaapi.MariaEduardaZabel.service.CategoriaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categoria")
public class CategoriaController {

    private final CategoriaService service;

    @PostMapping
    public ResponseEntity<CategoriaResponseDTO> cadastrarCategoria(@Valid @RequestBody CategoriaRequestDTO categoria){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrarCategoria(categoria));
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponseDTO>> listarCategoria(){
        return ResponseEntity.ok(service.listarCategoria());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponseDTO> buscarCategoriaPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarCategoria(id));
    }

    @GetMapping("/categoria/{id}")
    public ResponseEntity<List<ProdutoResponseDTO>> buscarPorCategoria(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarProdutoPorCategoria(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponseDTO> atualizarCategoria(@Valid @PathVariable Long id, @RequestBody CategoriaRequestDTO categoria){
        return ResponseEntity.ok(service.atualizarCategoria(id, categoria));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCategoria(@PathVariable Long id){
        service.deletarCategoria(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

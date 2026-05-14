package com.weg.provaapi.MariaEduardaZabel.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.weg.provaapi.MariaEduardaZabel.dto.categoria.CategoriaRequestDTO;
import com.weg.provaapi.MariaEduardaZabel.dto.categoria.CategoriaResponseDTO;
import com.weg.provaapi.MariaEduardaZabel.model.Categoria;

@Component
public class CategoriaMapper {

    public Categoria toEntity(CategoriaRequestDTO categoria){
        return new Categoria(categoria.nome());
    }

    public CategoriaResponseDTO toDTO(Categoria categoria){
        return new CategoriaResponseDTO(
            categoria.getId(), 
            categoria.getNome());
    }

    public List<CategoriaResponseDTO> toDTOList(List<Categoria> categorias){
        return categorias.stream()
                         .map(this::toDTO)
                         .toList();
    }

}

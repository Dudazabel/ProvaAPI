package com.weg.provaapi.MariaEduardaZabel.repositoy;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.weg.provaapi.MariaEduardaZabel.model.Categoria;
import com.weg.provaapi.MariaEduardaZabel.model.Produto;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long>{

    @Query("SELECT p FROM Produtos p WHERE p.categoria.id = :idCtegoria")
    List<Produto> buscarProdutosPorCategoria(@Param("idCtegoria") Long idCategoria);
}

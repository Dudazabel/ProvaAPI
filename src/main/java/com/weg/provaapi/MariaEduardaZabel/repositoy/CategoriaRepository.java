package com.weg.provaapi.MariaEduardaZabel.repositoy;

import com.weg.provaapi.MariaEduardaZabel.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.weg.provaapi.MariaEduardaZabel.model.Categoria;

import java.util.List;


@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long>{

    @Query("SELECT p FROM Produto p WHERE p.categoria.id = :idCategoria")
    List<Produto> buscarProdutosPorCategoria(@Param("idCategoria") Long idCategoria);
}

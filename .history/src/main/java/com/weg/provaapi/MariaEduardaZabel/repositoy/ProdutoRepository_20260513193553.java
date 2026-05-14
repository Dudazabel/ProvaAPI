package com.weg.provaapi.MariaEduardaZabel.repositoy;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.weg.provaapi.MariaEduardaZabel.model.Produto;
import com.weg.provaapi.MariaEduardaZabel.projection.RelatorioSimplificado;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long>{

    @Query("SELECT p FROM Produtos p WHERE p.categoria.id = :idCtegoria")
    List<Produto> buscarProdutosPorCategoria(@Param("idCtegoria") Long idCategoria);

    @Query(value = """
                SELECT p.nome, 
                       p.preco, 
                       c.nome 
                FROM produtos p 
                JOIN categoria c
                IN p.categoria_id = c.id
            """
            ,nativeQuery = true)
    List<RelatorioSimplificado> buscarRelattorio();

}
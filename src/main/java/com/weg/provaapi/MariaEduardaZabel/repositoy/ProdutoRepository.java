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

    @Query(value = """
                SELECT p.nome AS nomeProduto, 
                       p.preco AS precoProduto, 
                       c.nome AS nomeCategoria
                FROM produto p 
                JOIN categoria c
                ON p.categoria_id = c.id
            """
            ,nativeQuery = true)
    List<RelatorioSimplificado> buscarRelatorio();

}
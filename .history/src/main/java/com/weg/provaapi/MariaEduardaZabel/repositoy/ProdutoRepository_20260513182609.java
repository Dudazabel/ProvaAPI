package com.weg.provaapi.MariaEduardaZabel.repositoy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.weg.provaapi.MariaEduardaZabel.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long>{

}

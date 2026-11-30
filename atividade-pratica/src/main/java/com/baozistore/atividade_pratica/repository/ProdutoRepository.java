package com.baozistore.atividade_pratica.repository;

import com.baozistore.atividade_pratica.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}

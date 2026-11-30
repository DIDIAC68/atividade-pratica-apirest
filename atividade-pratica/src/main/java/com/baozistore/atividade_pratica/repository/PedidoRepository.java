package com.baozistore.atividade_pratica.repository;

import com.baozistore.atividade_pratica.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}

package com.baozistore.atividade_pratica.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "Pedidos")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "clienteId", nullable = false)
    private Long clienteId;
    @Column(name = "produtoId", nullable = false)
    private Long produtoId;
    @Column(name = "quantidade", nullable = false)
    private Integer quantidade;
}

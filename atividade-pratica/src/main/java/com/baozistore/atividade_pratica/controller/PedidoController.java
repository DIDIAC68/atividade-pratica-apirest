package com.baozistore.atividade_pratica.controller;
import com.baozistore.atividade_pratica.model.Pedido;
import com.baozistore.atividade_pratica.repository.PedidoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoRepository pedidoRepository;

    public PedidoController(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> savePedido(@RequestBody Pedido pedido) {

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        return ResponseEntity.status(201).body(
                Map.of(
                        "mensagem", "Pedido cadastrado com sucesso",
                        "pedido", pedidoSalvo
                )
        );
    }

    @GetMapping("/{id}")
    public Pedido findPedidoById(@PathVariable Long id) {
        return pedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }
    @GetMapping
    public List<Pedido> findAllPedidos(){
        return pedidoRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deletePedidoById(@PathVariable Long id) {

        pedidoRepository.deleteById(id);

        return ResponseEntity.ok(
                Map.of("mensagem", "Pedido deletado com sucesso")
        );
    }

}

package com.baozistore.atividade_pratica.controller;
import com.baozistore.atividade_pratica.model.Cliente;
import com.baozistore.atividade_pratica.repository.ClienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteRepository clienteRepository;
    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> criarCliente(@RequestBody Cliente cliente) {

        Cliente clienteSalvo = clienteRepository.save(cliente);

        return ResponseEntity.status(201).body(
                Map.of(
                        "mensagem", "Cliente cadastrado com sucesso",
                        "cliente", clienteSalvo
                )
        );
    }

    @GetMapping("/{id}")
    public Cliente buscarClientePorId(@PathVariable Long id){
        return clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    @GetMapping
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deletarCliente(@PathVariable Long id) {

        clienteRepository.deleteById(id);

        return ResponseEntity.ok(
                Map.of("mensagem", "Cliente deletado com sucesso")
        );
    }
}

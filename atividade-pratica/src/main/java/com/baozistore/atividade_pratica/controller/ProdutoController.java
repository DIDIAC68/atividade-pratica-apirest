package com.baozistore.atividade_pratica.controller;
import com.baozistore.atividade_pratica.model.Produto;
import com.baozistore.atividade_pratica.repository.ProdutoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoRepository produtoRepository;
    public ProdutoController(ProdutoRepository produtoRepository){
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> saveProduto(@RequestBody Produto produto) {

        Produto produtoSalvo = produtoRepository.save(produto);

        return ResponseEntity.status(201).body(
                Map.of(
                        "mensagem", "Produto cadastrado com sucesso",
                        "produto", produtoSalvo
                )
        );
    }

    @GetMapping("/{id}")
    public Produto getProduto(@PathVariable Long id){
        return produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    @GetMapping
    public List<Produto> getProdutos(){
       return produtoRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deletarProduto(@PathVariable Long id) {

        produtoRepository.deleteById(id);

        return ResponseEntity.ok(
                Map.of("mensagem", "Produto deletado com sucesso")
        );
    }
}

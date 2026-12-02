package br.edu.uniesp.salgateria.produto.controller;

import br.edu.uniesp.salgateria.produto.dto.CriarProdutoRequest;
import br.edu.uniesp.salgateria.produto.response.ProdutoResponse;
import br.edu.uniesp.salgateria.produto.service.ProdutoService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/produtos")
@RestController
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<ProdutoResponse> criar(
            @RequestBody CriarProdutoRequest criarProdutoRequest) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(produtoService.criarProduto(criarProdutoRequest));
    }

    @GetMapping
    public ResponseEntity<Page<ProdutoResponse>> listar(Pageable pageable) {
        return ResponseEntity.ok(produtoService.listarProdutos(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(produtoService.buscarProdutoPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponse> atualizar(
            @PathVariable Long id,
            @RequestBody CriarProdutoRequest criarProdutoRequest) {

        return ResponseEntity.ok(produtoService.atualizarProduto(id, criarProdutoRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> inativar(@PathVariable Long id) {
        produtoService.inativarProduto(id);
        return ResponseEntity.noContent().build();
    }
}

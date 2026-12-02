package br.edu.uniesp.salgateria.pagamento.controller;

import br.edu.uniesp.salgateria.pagamento.dto.CriarPagamentoRequest;
import br.edu.uniesp.salgateria.pagamento.dto.PagamentoResponse;
import br.edu.uniesp.salgateria.pagamento.service.PagamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pagamentos")
@RequiredArgsConstructor
public class PagamentoController {

    private final PagamentoService pagamentoService;

    @PostMapping
    public ResponseEntity<PagamentoResponse> criarPagamento(
            @Valid @RequestBody CriarPagamentoRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pagamentoService.criarPagamento(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagamentoResponse> buscarPagamento(@PathVariable Long id) {
        return ResponseEntity.ok(pagamentoService.buscarPagamento(id));
    }
}

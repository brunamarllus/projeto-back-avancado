package br.edu.uniesp.salgateria.pedido.controller;

import br.edu.uniesp.salgateria.pedido.dto.AlterarStatusRequest;
import br.edu.uniesp.salgateria.pedido.dto.PedidoRequest;
import br.edu.uniesp.salgateria.pedido.dto.PedidoResponse;
import br.edu.uniesp.salgateria.pedido.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<PedidoResponse> criarPedido(@RequestBody PedidoRequest pedidoRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pedidoService.criarPedido(pedidoRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @GetMapping("/rastreio/{codigo}")
    public ResponseEntity<PedidoResponse> buscarPorCodigoRastreio(@PathVariable String codigo) {
        return ResponseEntity.ok(pedidoService.buscarPorCodigoRastreio(codigo));
    }

    @PatchMapping("/{id}/concluir")
    public ResponseEntity<PedidoResponse> concluirPedido(@PathVariable Long id,
                                                         @RequestBody AlterarStatusRequest request) {
        return ResponseEntity.ok(pedidoService.concluirPedido(id, request));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<PedidoResponse> cancelarPedido(@PathVariable Long id,
                                                         @RequestBody AlterarStatusRequest request) {
        return ResponseEntity.ok(pedidoService.cancelarPedido(id, request));
    }
}

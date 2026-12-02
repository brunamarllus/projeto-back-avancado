package br.edu.uniesp.salgateria.cliente.controller;

import br.edu.uniesp.salgateria.cliente.dto.ClienteRequest;
import br.edu.uniesp.salgateria.cliente.dto.ClienteResponse;
import br.edu.uniesp.salgateria.cliente.service.ClienteService;
import br.edu.uniesp.salgateria.pedido.dto.PedidoResponse;
import br.edu.uniesp.salgateria.pedido.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/clientes")
@RestController
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteServices;
    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<ClienteResponse> cadastrarCliente(@RequestBody ClienteRequest clienteRequest) {
        ClienteResponse clienteResponse = clienteServices.cadastrarCliente(clienteRequest);
        return ResponseEntity.ok(clienteResponse);
    }

    @GetMapping("/{id}/pedidos")
    public ResponseEntity<List<PedidoResponse>> listarPedidosDoCliente(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.listarPorCliente(id));
    }
}

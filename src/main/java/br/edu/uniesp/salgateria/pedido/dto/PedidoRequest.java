package br.edu.uniesp.salgateria.pedido.dto;

import java.time.LocalDate;
import java.util.List;

public record PedidoRequest(
        Long clienteId,
        List<ItemPedidoRequest> itens,
        LocalDate dataEntregaPrevista,
        String observacao,
        String responsavel
) {
}

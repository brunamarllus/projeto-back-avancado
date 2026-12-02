package br.edu.uniesp.salgateria.pedido.dto;

public record ItemPedidoRequest(
        Long produtoId,
        Integer quantidade
) {
}

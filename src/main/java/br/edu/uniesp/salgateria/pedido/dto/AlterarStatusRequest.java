package br.edu.uniesp.salgateria.pedido.dto;

public record AlterarStatusRequest(
        String responsavel,
        String motivo
) {
}

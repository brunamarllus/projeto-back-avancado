package br.edu.uniesp.salgateria.pedido.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponse(
        Long id,
        Long clienteId,
        List<ItemPedidoResponse> itens,
        BigDecimal precoTotal,
        BigDecimal valorPago,
        BigDecimal saldoRestante,
        String status,
        String codigoRastreio,
        LocalDate dataEntregaPrevista,
        LocalDateTime dataPedido
) {
}

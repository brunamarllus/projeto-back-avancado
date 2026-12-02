package br.edu.uniesp.salgateria.pedido.service;

import br.edu.uniesp.salgateria.cliente.entity.ClienteEntity;
import br.edu.uniesp.salgateria.cliente.repository.ClienteRepository;
import br.edu.uniesp.salgateria.produto.entity.ProdutoEntity;
import br.edu.uniesp.salgateria.produto.repository.ProdutoRepository;
import br.edu.uniesp.salgateria.pedido.dto.AlterarStatusRequest;
import br.edu.uniesp.salgateria.pedido.dto.ItemPedidoRequest;
import br.edu.uniesp.salgateria.pedido.dto.ItemPedidoResponse;
import br.edu.uniesp.salgateria.pedido.dto.PedidoRequest;
import br.edu.uniesp.salgateria.pedido.dto.PedidoResponse;
import br.edu.uniesp.salgateria.pedido.entity.PedidoEntity;
import br.edu.uniesp.salgateria.pedido.repository.PedidoRepository;
import br.edu.uniesp.salgateria.shared.exception.RecursoNaoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    @Transactional
    public PedidoResponse criarPedido(PedidoRequest pedidoRequest) {

        ClienteEntity cliente = clienteRepository.findById(pedidoRequest.clienteId())
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado."));

        if (pedidoRequest.itens() == null || pedidoRequest.itens().isEmpty()) {
            throw new IllegalArgumentException("O pedido deve ter pelo menos um item.");
        }

        PedidoEntity pedidoEntity = new PedidoEntity(
                cliente,
                pedidoRequest.dataEntregaPrevista(),
                pedidoRequest.observacao(),
                pedidoRequest.responsavel()
        );

        for (ItemPedidoRequest item : pedidoRequest.itens()) {
            if (item.produtoId() == null || item.quantidade() == null) {
                throw new IllegalArgumentException("Cada item deve ter produto e quantidade.");
            }

            ProdutoEntity produto = produtoRepository.findById(item.produtoId())
                    .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado: " + item.produtoId()));

            pedidoEntity.adicionarItem(produto, item.quantidade());
        }

        pedidoRepository.save(pedidoEntity);

        return paraResponse(pedidoEntity);
    }

    @Transactional(readOnly = true)
    public PedidoResponse buscarPorId(Long id) {
        return paraResponse(buscarPedido(id));
    }

    @Transactional(readOnly = true)
    public PedidoResponse buscarPorCodigoRastreio(String codigo) {
        PedidoEntity pedido = pedidoRepository.findByCodigoRastreio(codigo)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido", codigo));

        return paraResponse(pedido);
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listarPorCliente(Long clienteId) {
        if (!clienteRepository.existsById(clienteId)) {
            throw new RecursoNaoEncontradoException("Cliente", clienteId);
        }

        return pedidoRepository.findByClienteIdOrderByDataPedidoDesc(clienteId).stream()
                .map(this::paraResponse)
                .toList();
    }

    @Transactional
    public PedidoResponse concluirPedido(Long id, AlterarStatusRequest request) {
        PedidoEntity pedido = buscarPedido(id);

        pedido.concluir(request.responsavel());

        return paraResponse(pedido);
    }

    @Transactional
    public PedidoResponse cancelarPedido(Long id, AlterarStatusRequest request) {
        PedidoEntity pedido = buscarPedido(id);

        pedido.cancelar(request.responsavel(), request.motivo());

        return paraResponse(pedido);
    }

    private PedidoEntity buscarPedido(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido", id));
    }

    private PedidoResponse paraResponse(PedidoEntity pedido) {
        List<ItemPedidoResponse> itens = pedido.getItens().stream()
                .map(item -> new ItemPedidoResponse(
                        item.getProduto().getId(),
                        item.getProduto().getNome(),
                        item.getQuantidade(),
                        item.getPrecoUnitario(),
                        item.subtotal()
                ))
                .toList();

        return new PedidoResponse(
                pedido.getId(),
                pedido.getCliente().getId(),
                itens,
                pedido.valorTotal(),
                pedido.valorPago(),
                pedido.saldoRestante(),
                pedido.getStatus().name(),
                pedido.getCodigoRastreio(),
                pedido.getDataEntregaPrevista(),
                pedido.getDataPedido()
        );
    }
}

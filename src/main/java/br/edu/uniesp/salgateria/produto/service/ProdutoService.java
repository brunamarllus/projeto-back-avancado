
package br.edu.uniesp.salgateria.produto.service;

import br.edu.uniesp.salgateria.produto.dto.CriarProdutoRequest;
import br.edu.uniesp.salgateria.produto.entity.ProdutoEntity;
import br.edu.uniesp.salgateria.produto.mapper.ProdutoMapper;
import br.edu.uniesp.salgateria.produto.repository.ProdutoRepository;
import br.edu.uniesp.salgateria.produto.response.ProdutoResponse;
import br.edu.uniesp.salgateria.shared.exception.RecursoNaoEncontradoException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    // CADASTRAR PRODUTO
    @Transactional
    public ProdutoResponse criarProduto(CriarProdutoRequest request) {

        ProdutoEntity produto = ProdutoMapper.converteParaEntidade(request);

        ProdutoEntity produtoSalvo = produtoRepository.save(produto);

        return ProdutoMapper.converterParaResposta(produtoSalvo);
    }

    // LISTAR PRODUTOS
    public Page<ProdutoResponse> listarProdutos(Pageable pageable) {

        return produtoRepository.findAll(pageable)
                .map(ProdutoMapper::converterParaResposta);
    }

    // BUSCAR PRODUTO POR ID
    public ProdutoResponse buscarProdutoPorId(Long id) {

        ProdutoEntity produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Produto", id));

        return ProdutoMapper.converterParaResposta(produto);
    }

    // ATUALIZAR PRODUTO
    @Transactional
    public ProdutoResponse atualizarProduto(Long id, CriarProdutoRequest request) {

        ProdutoEntity produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Produto", id));

        produto.alterarNome(request.nome());
        produto.alterarDescricao(request.descricao());
        produto.atualizarPreco(request.preco());

        ProdutoEntity produtoAtualizado = produtoRepository.save(produto);

        return ProdutoMapper.converterParaResposta(produtoAtualizado);
    }

    // INATIVAR PRODUTO (não apaga, pois ele pode estar em pedidos)
    @Transactional
    public void inativarProduto(Long id) {

        ProdutoEntity produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Produto", id));

        produto.inativar();
        produtoRepository.save(produto);
    }
}

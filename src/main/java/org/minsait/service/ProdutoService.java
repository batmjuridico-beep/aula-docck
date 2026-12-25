package org.minsait.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.minsait.dto.ProdutoRequestDTO;
import org.minsait.dto.ProdutoResponseDTO;
import org.minsait.entity.Produto;
import org.minsait.repository.ProdutoRepository;

import java.util.List;

@ApplicationScoped
public class ProdutoService {

    @Inject
    ProdutoRepository repository;

    public List<ProdutoResponseDTO> listar() {
        return repository.listarTodos()
                .stream()
                .map(ProdutoResponseDTO::fromEntity)
                .toList();
    }

    public List<ProdutoResponseDTO> buscarPorNome(String nome) {
        return repository.buscarPorNome(nome)
                .stream()
                .map(ProdutoResponseDTO::fromEntity)
                .toList();
    }

    public ProdutoResponseDTO buscar(Long id) {
        return ProdutoResponseDTO.fromEntity(buscarEntidade(id));
    }

    @Transactional
    public ProdutoResponseDTO criar(ProdutoRequestDTO dto) {
        Produto produto = new Produto();
        preencher(produto, dto);
        repository.salvar(produto);
        return ProdutoResponseDTO.fromEntity(produto);
    }

    @Transactional
    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto) {
        Produto produto = buscarEntidade(id);
        // Entidade gerenciada: o Hibernate faz o UPDATE sozinho (dirty checking)
        preencher(produto, dto);
        return ProdutoResponseDTO.fromEntity(produto);
    }

    @Transactional
    public void remover(Long id) {
        repository.remover(buscarEntidade(id));
    }

    // ---------- métodos auxiliares ----------

    private Produto buscarEntidade(Long id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado: " + id));
    }

    private void preencher(Produto produto, ProdutoRequestDTO dto) {
        produto.setNome(dto.nome());
        produto.setPreco(dto.preco());
        produto.setQuantidade(dto.quantidade());
    }
}
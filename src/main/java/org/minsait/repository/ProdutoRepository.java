package org.minsait.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import org.minsait.entity.Produto;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProdutoRepository {

    @Inject
    EntityManager em;

    public List<Produto> listarTodos() {
        return em.createQuery("SELECT p FROM Produto p ORDER BY p.id", Produto.class)
                .getResultList();
    }

    public List<Produto> buscarPorNome(String nome) {
        return em.createQuery(
                        "SELECT p FROM Produto p WHERE LOWER(p.nome) LIKE LOWER(:nome) ORDER BY p.id",
                        Produto.class)
                .setParameter("nome", "%" + nome + "%")
                .getResultList();
    }

    public Optional<Produto> buscarPorId(Long id) {
        return Optional.ofNullable(em.find(Produto.class, id));
    }

    public void salvar(Produto produto) {
        em.persist(produto);
    }

    public void remover(Produto produto) {
        em.remove(produto);
    }
}
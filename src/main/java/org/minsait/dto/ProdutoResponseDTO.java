package org.minsait.dto;

import org.minsait.entity.Produto;

import java.math.BigDecimal;

public record ProdutoResponseDTO(

    Long id,
    String nome,
    BigDecimal preco,
    Integer quantidade

) {

    public static ProdutoResponseDTO fromEntity(Produto produto) {
        return new ProdutoResponseDTO(
            produto.getId(),
            produto.getNome(),
            produto.getPreco(),
            produto.getQuantidade()
        );
    }
}
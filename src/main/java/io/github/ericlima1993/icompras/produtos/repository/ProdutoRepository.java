package io.github.ericlima1993.icompras.produtos.repository;

import io.github.ericlima1993.icompras.produtos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}

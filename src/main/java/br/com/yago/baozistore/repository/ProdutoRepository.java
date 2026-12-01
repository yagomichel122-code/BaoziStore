
package br.com.yago.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.yago.baozistore.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}


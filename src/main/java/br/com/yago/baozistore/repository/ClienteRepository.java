
package br.com.yago.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.yago.baozistore.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}


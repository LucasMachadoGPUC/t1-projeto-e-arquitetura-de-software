package br.pucrs.lucasmachadog.demo.repository;

import br.pucrs.lucasmachadog.demo.domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByCode(Long code);
}

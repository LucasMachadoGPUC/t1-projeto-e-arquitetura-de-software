package br.pucrs.lucasmachadog.demo.repository;

import br.pucrs.lucasmachadog.demo.domain.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository extends JpaRepository<Sale, String> {}

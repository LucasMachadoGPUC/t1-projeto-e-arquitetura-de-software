package br.pucrs.lucasmachadog.demo.service;

import br.pucrs.lucasmachadog.demo.domain.Client;
import br.pucrs.lucasmachadog.demo.dtos.ClientDTO;
import br.pucrs.lucasmachadog.demo.repository.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<ClientDTO> listAll() {
        return repo.findAll().stream().map(ClientDTO::from).toList();
    }

    @Transactional(readOnly = true)
    public Client getByCodeOrThrow(Long code) {
        return repo.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado"));
    }
}

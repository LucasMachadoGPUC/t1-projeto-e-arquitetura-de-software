package br.pucrs.lucasmachadog.demo.dtos;

import br.pucrs.lucasmachadog.demo.domain.Client;

public record ClientDTO(Long code, String name, String email) {
    public static ClientDTO from(Client c) {
        return new ClientDTO(c.getCode(), c.getName(), c.getEmail());
    }
}

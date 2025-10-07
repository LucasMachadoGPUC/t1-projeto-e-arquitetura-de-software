package br.pucrs.lucasmachadog.demo.controllers;

import br.pucrs.lucasmachadog.demo.dtos.ClientDTO;
import br.pucrs.lucasmachadog.demo.service.ClientService;
import br.pucrs.lucasmachadog.demo.web.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/acmebots")
public class ClientController {

    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @GetMapping(value = "/listaclientes", produces = "application/json")
    public ResponseEntity<ApiResponse<List<ClientDTO>>> listaClientes() {
        List<ClientDTO> lista = service.listAll();
        return ResponseEntity.ok(new ApiResponse<>(
                "ok",
                "Lista de clientes (" + lista.size() + ")",
                lista
        ));
    }

    @GetMapping(value = "/consultacliente", produces = "application/json")
    public ResponseEntity<ApiResponse<ClientDTO>> consultaCliente(@RequestParam("codigo") Long codigo) {
        ClientDTO dto = ClientDTO.from(service.getByCodeOrThrow(codigo));
        return ResponseEntity.ok(new ApiResponse<>(
                "ok",
                "Cliente encontrado",
                dto
        ));
    }
}

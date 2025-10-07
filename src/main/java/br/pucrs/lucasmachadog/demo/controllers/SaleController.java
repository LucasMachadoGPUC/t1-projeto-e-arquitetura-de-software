package br.pucrs.lucasmachadog.demo.controllers;

import br.pucrs.lucasmachadog.demo.dtos.SaleDTO;
import br.pucrs.lucasmachadog.demo.dtos.requests.CancelSaleRequest;
import br.pucrs.lucasmachadog.demo.dtos.requests.CreateSaleRequest;
import br.pucrs.lucasmachadog.demo.service.SaleService;
import br.pucrs.lucasmachadog.demo.web.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/acmebots")
public class SaleController {

    private final SaleService service;

    public SaleController(SaleService service) {
        this.service = service;
    }

    @GetMapping(value = "/listavendas", produces = "application/json")
    public List<SaleDTO> listaVendas() {
        return service.listAll();
    }

    @PostMapping(value = "/cadastro/cadvenda", consumes = "application/json", produces = "application/json")
    public ResponseEntity<ApiResponse<SaleDTO>> cadastrarVenda(@RequestBody @Valid CreateSaleRequest req) {
        boolean created = service.createSale(req);
        if (created) {
            SaleDTO dto = service.getByNumber(req.number());
            return ResponseEntity
                    .created(URI.create("/acmebots/vendas/" + dto.number()))
                    .body(new ApiResponse<>("created", "Venda registrada com sucesso", dto));
        }
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ApiResponse<>("conflict", "Já existe venda com número " + req.number(), null));
    }

    @DeleteMapping(value = "/cadastro/cancelavenda", consumes = "application/json", produces = "application/json")
    public ResponseEntity<ApiResponse<Void>> cancelarVenda(@RequestBody @Valid CancelSaleRequest req) {
        boolean ok = service.cancelSale(req);
        if (ok) {
            return ResponseEntity.ok(new ApiResponse<>("ok", "Venda cancelada", null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("not_found", "Venda não encontrada", null));
    }
}

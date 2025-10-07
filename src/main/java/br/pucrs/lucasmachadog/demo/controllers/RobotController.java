package br.pucrs.lucasmachadog.demo.controllers;

import br.pucrs.lucasmachadog.demo.domain.RobotStatus;
import br.pucrs.lucasmachadog.demo.dtos.RobotDTO;
import br.pucrs.lucasmachadog.demo.dtos.requests.CreateRobotImperialRequest;
import br.pucrs.lucasmachadog.demo.dtos.requests.CreateRobotMetricRequest;
import br.pucrs.lucasmachadog.demo.dtos.requests.ValidateRobotRequest;
import br.pucrs.lucasmachadog.demo.service.RobotService;
import br.pucrs.lucasmachadog.demo.web.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/acmebots")
public class RobotController {

    private final RobotService service;

    public RobotController(RobotService service) {
        this.service = service;
    }

    @GetMapping(value = "/listarobos", produces = "application/json")
    public List<RobotDTO> listarTodos() {
        return service.listAll();
    }

    @GetMapping(value = "/consultarobosdisponiveis", produces = "application/json")
    public List<RobotDTO> listarDisponiveis() {
        return service.listAvailable();
    }

    @PostMapping(value = "/validarobometric", consumes = "application/json", produces = "application/json")
    public List<RobotDTO> validarMetric(@RequestBody @Valid ValidateRobotRequest req) {
        return service.validateMetric(req);
    }

    @PostMapping(value = "/validaroboimperial", consumes = "application/json", produces = "application/json")
    public List<RobotDTO> validarImperial(@RequestBody @Valid ValidateRobotRequest req) {
        return service.validateImperial(req);
    }

    @PostMapping(value = "/cadastro/cadrobometric", consumes = "application/json", produces = "application/json")
    public ResponseEntity<ApiResponse<RobotDTO>> cadastrarMetric(@RequestBody @Valid CreateRobotMetricRequest req) {
        boolean created = service.createMetric(req);
        if (created) {
            RobotDTO dto = service.getDTOOrThrow(req.id());
            return ResponseEntity
                    .created(URI.create("/acmebots/robos/" + dto.id()))
                    .body(new ApiResponse<>("created", "Robô cadastrado com sucesso", dto));
        }
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ApiResponse<>("conflict", "Já existe robô com id " + req.id(), null));
    }

    @PostMapping(value = "/cadastro/cadroboimperial", consumes = "application/json", produces = "application/json")
    public ResponseEntity<ApiResponse<RobotDTO>> cadastrarImperial(@RequestBody @Valid CreateRobotImperialRequest req) {
        boolean created = service.createImperial(req);
        if (created) {
            RobotDTO dto = service.getDTOOrThrow(req.id());
            return ResponseEntity
                    .created(URI.create("/acmebots/robos/" + dto.id()))
                    .body(new ApiResponse<>("created", "Robô (imperial) cadastrado com sucesso", dto));
        }
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ApiResponse<>("conflict", "Já existe robô com id " + req.id(), null));
    }

    @PutMapping(value = "/cadastro/atualizarobo/{id}/estado/{status}", produces = "application/json")
    public RobotDTO atualizarStatus(@PathVariable String id, @PathVariable RobotStatus status) {
        return service.updateStatus(id, status);
    }
}

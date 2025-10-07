package br.pucrs.lucasmachadog.demo.service;

import br.pucrs.lucasmachadog.demo.domain.Robot;
import br.pucrs.lucasmachadog.demo.domain.RobotStatus;
import br.pucrs.lucasmachadog.demo.dtos.RobotDTO;
import br.pucrs.lucasmachadog.demo.dtos.requests.CreateRobotImperialRequest;
import br.pucrs.lucasmachadog.demo.dtos.requests.CreateRobotMetricRequest;
import br.pucrs.lucasmachadog.demo.dtos.requests.ValidateRobotRequest;
import br.pucrs.lucasmachadog.demo.repository.RobotRepository;
import br.pucrs.lucasmachadog.demo.util.DateUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RobotService {

    private final RobotRepository repo;
    private final UnitConversionService conv;

    public RobotService(RobotRepository repo, UnitConversionService conv) {
        this.repo = repo;
        this.conv = conv;
    }

    @Transactional(readOnly = true)
    public List<RobotDTO> listAll() {
        return repo.findAll().stream().map(RobotDTO::from).toList();
    }

    public List<RobotDTO> listAvailable() {
        refreshAgingDiscards();
        return repo.findByStatus(RobotStatus.AVAILABLE).stream().map(RobotDTO::from).toList();
    }

    @Transactional
    public boolean createMetric(CreateRobotMetricRequest r) {
        if (repo.existsById(r.id())) return false;
        repo.save(new Robot(r.id(), r.model(), r.valueUsd(), r.autonomyKm(), r.loadKg(), r.maxTempC()));
        return true;
    }

    @Transactional
    public boolean createImperial(CreateRobotImperialRequest r) {
        if (repo.existsById(r.id())) return false;
        var robot = new Robot(
                r.id(),
                r.model(),
                r.valueUsd(),
                conv.milesToKm(r.autonomyMiles()),
                conv.lbToKg(r.loadLb()),
                conv.fToC(r.maxTempF())
        );
        repo.save(robot);
        return true;
    }

    public List<RobotDTO> validateMetric(ValidateRobotRequest req) {
        refreshAgingDiscards();
        return repo.findByStatus(RobotStatus.AVAILABLE).stream()
                .filter(r -> r.getAutonomyKm() >= req.autonomia()
                        && r.getLoadKg() >= req.carga()
                        && r.getMaxTempC() >= req.temperatura())
                .map(RobotDTO::from)
                .toList();
    }

    public List<RobotDTO> validateImperial(ValidateRobotRequest reqImperial) {
        double minAutKm = conv.milesToKm(reqImperial.autonomia());
        double minLoadKg = conv.lbToKg(reqImperial.carga());
        double minTempC = conv.fToC(reqImperial.temperatura());
        return validateMetric(new ValidateRobotRequest(minAutKm, minLoadKg, minTempC));
    }

    @Transactional
    public RobotDTO updateStatus(String id, RobotStatus status) {
        var robot = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Robô não encontrado"));
        robot.setStatus(status);
        if (status == RobotStatus.DISCARDED) robot.setSoldAt(null);
        repo.save(robot);
        return RobotDTO.from(robot);
    }

    @Transactional
    public void refreshAgingDiscards() {
        repo.findAll().forEach(r -> {
            boolean discardByRegister = DateUtil.moreThanYears(r.getRegisteredAt(), 7);
            boolean discardBySale = DateUtil.moreThanYears(r.getSoldAt(), 5);
            if ((discardByRegister || discardBySale) && r.getStatus() != RobotStatus.DISCARDED) {
                r.setStatus(RobotStatus.DISCARDED);
                repo.save(r);
            }
        });
    }

    @Transactional(readOnly = true)
    public Robot getOrThrow(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Robô não encontrado"));
    }

    @Transactional(readOnly = true)
    public RobotDTO getDTOOrThrow(String id) {
        return RobotDTO.from(getOrThrow(id));
    }
}

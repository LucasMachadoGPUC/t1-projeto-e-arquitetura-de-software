package br.pucrs.lucasmachadog.demo.service;

import br.pucrs.lucasmachadog.demo.domain.RobotStatus;
import br.pucrs.lucasmachadog.demo.domain.Sale;
import br.pucrs.lucasmachadog.demo.dtos.SaleDTO;
import br.pucrs.lucasmachadog.demo.dtos.requests.CancelSaleRequest;
import br.pucrs.lucasmachadog.demo.dtos.requests.CreateSaleRequest;
import br.pucrs.lucasmachadog.demo.repository.SaleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class SaleService {

    private final SaleRepository repo;
    private final ClientService clientService;
    private final RobotService robotService;
    private final PricingService pricingService;

    public SaleService(
            SaleRepository repo,
            ClientService clientService,
            RobotService robotService,
            PricingService pricingService
    ) {
        this.repo = repo;
        this.clientService = clientService;
        this.robotService = robotService;
        this.pricingService = pricingService;
    }

    @Transactional(readOnly = true)
    public List<SaleDTO> listAll() {
        return repo.findAll().stream().map(SaleDTO::from).toList();
    }

    @Transactional
    public boolean createSale(CreateSaleRequest req) {
        if (repo.existsById(req.number())) return false;

        robotService.refreshAgingDiscards();

        var client = clientService.getByCodeOrThrow(req.clientCode());
        var robot = robotService.getOrThrow(req.robotId());

        if (robot.getStatus() != RobotStatus.AVAILABLE)
            throw new IllegalStateException("Robô não está disponível");

        double finalUsd = pricingService.computeFinalUsd(
                robot.getValueUsd(),
                robot.getAutonomyKm(),
                robot.getLoadKg(),
                robot.getMaxTempC()
        );

        var sale = new Sale(req.number(), LocalDate.now(), finalUsd, client, robot);
        robot.setStatus(RobotStatus.SOLD);
        robot.setSoldAt(LocalDate.now());

        repo.save(sale);
        return true;
    }

    @Transactional
    public boolean cancelSale(CancelSaleRequest req) {
        var saleOpt = repo.findById(req.numero());
        if (saleOpt.isEmpty()) return false;

        var sale = saleOpt.get();
        var robot = sale.getRobot();

        if (robot.getStatus() == RobotStatus.SOLD) {
            robot.setStatus(RobotStatus.AVAILABLE);
            robot.setSoldAt(null);
        }

        repo.deleteById(req.numero());
        return true;
    }

    @Transactional(readOnly = true)
    public SaleDTO getByNumber(String number) {
        return repo.findById(number)
                .map(SaleDTO::from)
                .orElseThrow(() -> new IllegalArgumentException("Venda não encontrada"));
    }
}

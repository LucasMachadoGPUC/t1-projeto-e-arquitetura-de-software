package br.pucrs.lucasmachadog.demo.bootstrap;

import br.pucrs.lucasmachadog.demo.domain.Client;
import br.pucrs.lucasmachadog.demo.domain.Robot;
import br.pucrs.lucasmachadog.demo.dtos.requests.CreateSaleRequest;
import br.pucrs.lucasmachadog.demo.repository.ClientRepository;
import br.pucrs.lucasmachadog.demo.repository.RobotRepository;
import br.pucrs.lucasmachadog.demo.service.SaleService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(ClientRepository cRepo, RobotRepository rRepo, SaleService saleService) {
        return args -> {
            // Clientes
            var c1 = cRepo.save(new Client(1001L, "Alice", "alice@acme.com"));
            var c2 = cRepo.save(new Client(1002L, "Bob", "bob@acme.com"));
            var c3 = cRepo.save(new Client(1003L, "Carol", "carol@acme.com"));

            // Robôs
            rRepo.save(new Robot("R-100", "Atlas X", 800, 200, 50, 80));
            rRepo.save(new Robot("R-101", "Atlas Y", 1200, 300, 100, 120));
            rRepo.save(new Robot("R-102", "Mule A", 500, 150, 200, 90));
            rRepo.save(new Robot("R-103", "Mule B", 700, 250, 150, 110));
            rRepo.save(new Robot("R-104", "Scout 1", 400, 180, 40, 70));
            rRepo.save(new Robot("R-105", "Scout 2", 900, 220, 80, 95));
            rRepo.save(new Robot("R-106", "Heavy 9", 2000, 120, 300, 100));
            rRepo.save(new Robot("R-107", "Heavy 10", 2500, 100, 400, 130));
            rRepo.save(new Robot("R-108", "Nano S", 350, 160, 20, 60));
            rRepo.save(new Robot("R-109", "Nano T", 380, 140, 25, 65));

            // 2 vendas
            saleService.createSale(new CreateSaleRequest("S-0001", 1001L, "R-100"));
            saleService.createSale(new CreateSaleRequest("S-0002", 1002L, "R-105"));
        };
    }
}

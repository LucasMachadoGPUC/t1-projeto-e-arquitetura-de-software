package br.pucrs.lucasmachadog.demo.repository;

import br.pucrs.lucasmachadog.demo.domain.Robot;
import br.pucrs.lucasmachadog.demo.domain.RobotStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RobotRepository extends JpaRepository<Robot, String> {
    List<Robot> findByStatus(RobotStatus status);
}

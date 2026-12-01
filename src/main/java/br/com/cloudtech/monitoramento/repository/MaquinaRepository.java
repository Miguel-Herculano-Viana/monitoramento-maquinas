package br.com.cloudtech.monitoramento.repository;

import br.com.cloudtech.monitoramento.models.Maquina;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaquinaRepository extends JpaRepository<Maquina, Long> {
}

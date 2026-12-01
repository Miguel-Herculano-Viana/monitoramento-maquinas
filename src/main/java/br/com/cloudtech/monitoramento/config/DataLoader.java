package br.com.cloudtech.monitoramento.config;

import br.com.cloudtech.monitoramento.models.Maquina;
import br.com.cloudtech.monitoramento.models.Producao;
import br.com.cloudtech.monitoramento.repository.MaquinaRepository;
import br.com.cloudtech.monitoramento.repository.ProducaoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Carrega dados de exemplo ao iniciar a aplicação.
 */
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner carregarDados(MaquinaRepository maquinaRepository, ProducaoRepository producaoRepository) {
        return args -> {
            if (maquinaRepository.count() == 0) {
                Maquina cnc = maquinaRepository.save(new Maquina("Máquina CNC 01", "CNC", "Usinagem", "em operação"));
                Maquina prensa = maquinaRepository.save(new Maquina("Prensa 02", "Prensa hidráulica", "Estamparia", "parada"));
                producaoRepository.save(new Producao(cnc.getId(), 12.5, "08:30", 150));
                producaoRepository.save(new Producao(prensa.getId(), 20.0, "07:00", 90));
            }
        };
    }
}

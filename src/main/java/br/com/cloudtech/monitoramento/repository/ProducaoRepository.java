package br.com.cloudtech.monitoramento.repository;

import java.util.List;

import br.com.cloudtech.monitoramento.models.Producao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProducaoRepository extends JpaRepository<Producao, Long> {

    /** O Spring Data gera a consulta a partir do nome do método. */
    List<Producao> findByMaquinaId(Long maquinaId);
}

package br.com.cloudtech.monitoramento.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import br.com.cloudtech.monitoramento.models.Producao;
import br.com.cloudtech.monitoramento.repository.MaquinaRepository;
import br.com.cloudtech.monitoramento.repository.ProducaoRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producao")
public class ProducaoController {

    private final ProducaoRepository producaoRepository;
    private final MaquinaRepository maquinaRepository;

    public ProducaoController(ProducaoRepository producaoRepository, MaquinaRepository maquinaRepository) {
        this.producaoRepository = producaoRepository;
        this.maquinaRepository = maquinaRepository;
    }

    /**
     * GET /producao : consulta os dados de produção e consumo (RF04).
     * Com ?maquinaId=1 devolve só o histórico daquela máquina.
     */
    @GetMapping
    public List<Producao> consultar(@RequestParam(required = false) Long maquinaId) {
        if (maquinaId == null) {
            return producaoRepository.findAll();
        }
        return producaoRepository.findByMaquinaId(maquinaId);
    }

    /** POST /producao : registra dados de produção (RF02, 201 Created). */
    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Producao producao) {
        if (!maquinaRepository.existsById(producao.getMaquinaId())) {
            return maquinaInexistente(producao.getMaquinaId());
        }
        producao.setId(null);
        Producao salva = producaoRepository.save(producao);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    /** PUT /producao/{id} : corrige um registro (200 OK ou 404). */
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @Valid @RequestBody Producao dados) {
        Optional<Producao> existente = producaoRepository.findById(id);
        if (existente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("erro", "Registro de produção não encontrado: " + id));
        }
        if (!maquinaRepository.existsById(dados.getMaquinaId())) {
            return maquinaInexistente(dados.getMaquinaId());
        }
        Producao producao = existente.get();
        producao.setMaquinaId(dados.getMaquinaId());
        producao.setConsumoKw(dados.getConsumoKw());
        producao.setHorarioAcionamento(dados.getHorarioAcionamento());
        producao.setPecasProduzidas(dados.getPecasProduzidas());
        return ResponseEntity.ok(producaoRepository.save(producao));
    }

    /** DELETE /producao/{id} : remove um registro (204 ou 404). */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> remover(@PathVariable Long id) {
        if (!producaoRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("erro", "Registro de produção não encontrado: " + id));
        }
        producaoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private ResponseEntity<?> maquinaInexistente(Long maquinaId) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("erro", "Máquina não encontrada: " + maquinaId));
    }
}

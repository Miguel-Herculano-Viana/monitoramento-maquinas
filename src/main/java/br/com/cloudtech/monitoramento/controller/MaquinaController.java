package br.com.cloudtech.monitoramento.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import br.com.cloudtech.monitoramento.models.Maquina;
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
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/maquinas")
public class MaquinaController {

    private final MaquinaRepository maquinaRepository;
    private final ProducaoRepository producaoRepository;

    public MaquinaController(MaquinaRepository maquinaRepository, ProducaoRepository producaoRepository) {
        this.maquinaRepository = maquinaRepository;
        this.producaoRepository = producaoRepository;
    }

    /** GET /maquinas : lista as máquinas cadastradas (RF03). */
    @GetMapping
    public List<Maquina> listar() {
        return maquinaRepository.findAll();
    }

    /** GET /maquinas/{id} : consulta uma máquina (404 se não existir). */
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Optional<Maquina> maquina = maquinaRepository.findById(id);
        if (maquina.isEmpty()) {
            return naoEncontrada(id);
        }
        return ResponseEntity.ok(maquina.get());
    }

    /** POST /maquinas/cadastro : cadastra uma máquina (RF01, 201 Created). */
    @PostMapping("/cadastro")
    public ResponseEntity<Maquina> cadastrar(@Valid @RequestBody Maquina maquina) {
        maquina.setId(null);
        Maquina salva = maquinaRepository.save(maquina);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    /** PUT /maquinas/{id} : atualiza uma máquina (200 OK ou 404). */
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @Valid @RequestBody Maquina dados) {
        Optional<Maquina> existente = maquinaRepository.findById(id);
        if (existente.isEmpty()) {
            return naoEncontrada(id);
        }
        Maquina maquina = existente.get();
        maquina.setNome(dados.getNome());
        maquina.setTipo(dados.getTipo());
        maquina.setSetor(dados.getSetor());
        maquina.setStatus(dados.getStatus());
        return ResponseEntity.ok(maquinaRepository.save(maquina));
    }

    /** DELETE /maquinas/{id} : remove a máquina e o histórico dela (204 ou 404). */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> remover(@PathVariable Long id) {
        if (!maquinaRepository.existsById(id)) {
            return naoEncontrada(id);
        }
        producaoRepository.deleteAll(producaoRepository.findByMaquinaId(id));
        maquinaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private ResponseEntity<?> naoEncontrada(Long id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("erro", "Máquina não encontrada: " + id));
    }
}

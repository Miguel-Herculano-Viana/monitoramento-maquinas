package br.com.cloudtech.monitoramento;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import br.com.cloudtech.monitoramento.models.Maquina;
import br.com.cloudtech.monitoramento.models.Producao;
import br.com.cloudtech.monitoramento.repository.MaquinaRepository;
import br.com.cloudtech.monitoramento.repository.ProducaoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Testes automatizados (JUnit 5 + MockMvc) dos endpoints da API.
 */
@SpringBootTest
@AutoConfigureMockMvc
class MonitoramentoApiTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MaquinaRepository maquinaRepository;

    @Autowired
    private ProducaoRepository producaoRepository;

    private Maquina maquina;

    @BeforeEach
    void prepararBanco() {
        producaoRepository.deleteAll();
        maquinaRepository.deleteAll();
        maquina = maquinaRepository.save(new Maquina("Máquina CNC 01", "CNC", "Usinagem", "em operação"));
        producaoRepository.save(new Producao(maquina.getId(), 12.5, "08:30", 150));
    }

    // a) A página inicial responde corretamente
    @Test
    void paginaInicialDeveResponder200() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.mensagem").exists());
    }

    // b) /status retorna aplicação online
    @Test
    void statusDeveRetornarAplicacaoOnline() throws Exception {
        mockMvc.perform(get("/status"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("online"))
                .andExpect(jsonPath("$.mensagem").exists());
    }

    // c) É possível cadastrar uma máquina
    @Test
    void deveCadastrarUmaMaquina() throws Exception {
        String json = """
                {
                  "nome": "Máquina CNC 02",
                  "tipo": "CNC",
                  "setor": "Usinagem",
                  "status": "em operação"
                }
                """;

        mockMvc.perform(post("/maquinas/cadastro")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.tipo").value("CNC"));
    }

    // d) É possível listar as máquinas cadastradas
    @Test
    void deveListarAsMaquinasCadastradas() throws Exception {
        mockMvc.perform(get("/maquinas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].tipo").value("CNC"));
    }

    // e) É possível registrar dados de produção
    @Test
    void deveRegistrarDadosDeProducao() throws Exception {
        String json = """
                {
                  "maquinaId": %d,
                  "consumoKw": 14.2,
                  "horarioAcionamento": "09:15",
                  "pecasProduzidas": 80
                }
                """.formatted(maquina.getId());

        mockMvc.perform(post("/producao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.pecasProduzidas").value(80));
    }

    // Consulta dos dados de produção (RF04)
    @Test
    void deveConsultarOsDadosDeProducaoDaMaquina() throws Exception {
        mockMvc.perform(get("/producao").param("maquinaId", String.valueOf(maquina.getId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].horarioAcionamento").value("08:30"));
    }

    // f) Os endpoints retornam o código HTTP adequado
    @Test
    void maquinaInexistenteDeveRetornar404() throws Exception {
        mockMvc.perform(get("/maquinas/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void cadastroSemNomeDeveRetornar400() throws Exception {
        String json = """
                { "nome": "", "tipo": "CNC", "setor": "Usinagem", "status": "parada" }
                """;

        mockMvc.perform(post("/maquinas/cadastro")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    void producaoDeMaquinaInexistenteDeveRetornar400() throws Exception {
        String json = """
                { "maquinaId": 999999, "consumoKw": 10.0, "horarioAcionamento": "08:00", "pecasProduzidas": 10 }
                """;

        mockMvc.perform(post("/producao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deveAtualizarUmaMaquina() throws Exception {
        String json = """
                { "nome": "Máquina CNC 01", "tipo": "CNC", "setor": "Usinagem", "status": "parada" }
                """;

        mockMvc.perform(put("/maquinas/" + maquina.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("parada"));
    }

    @Test
    void deveRemoverUmaMaquina() throws Exception {
        mockMvc.perform(delete("/maquinas/" + maquina.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/maquinas/" + maquina.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    void versaoDeveRetornar200() throws Exception {
        mockMvc.perform(get("/versao"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.versao").exists());
    }
}

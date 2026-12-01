package br.com.cloudtech.monitoramento.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;

/**
 * Registro de produção e consumo de uma máquina (tabela "producao").
 * Cada registro novo forma o histórico básico de produção e consumo.
 */
@Entity
@Table(name = "producao")
public class Producao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "maquinaId é obrigatório")
    private Long maquinaId;

    @NotNull(message = "consumoKw é obrigatório")
    @PositiveOrZero(message = "consumoKw não pode ser negativo")
    private Double consumoKw;

    /** Horário no formato HH:mm, por exemplo "08:30". */
    @NotBlank(message = "horarioAcionamento é obrigatório")
    @Pattern(regexp = "^([01]\\d|2[0-3]):[0-5]\\d$", message = "horarioAcionamento deve estar no formato HH:mm")
    private String horarioAcionamento;

    @NotNull(message = "pecasProduzidas é obrigatório")
    @PositiveOrZero(message = "pecasProduzidas não pode ser negativo")
    private Integer pecasProduzidas;

    public Producao() {
    }

    public Producao(Long maquinaId, Double consumoKw, String horarioAcionamento, Integer pecasProduzidas) {
        this.maquinaId = maquinaId;
        this.consumoKw = consumoKw;
        this.horarioAcionamento = horarioAcionamento;
        this.pecasProduzidas = pecasProduzidas;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getMaquinaId() { return maquinaId; }
    public void setMaquinaId(Long maquinaId) { this.maquinaId = maquinaId; }

    public Double getConsumoKw() { return consumoKw; }
    public void setConsumoKw(Double consumoKw) { this.consumoKw = consumoKw; }

    public String getHorarioAcionamento() { return horarioAcionamento; }
    public void setHorarioAcionamento(String horarioAcionamento) { this.horarioAcionamento = horarioAcionamento; }

    public Integer getPecasProduzidas() { return pecasProduzidas; }
    public void setPecasProduzidas(Integer pecasProduzidas) { this.pecasProduzidas = pecasProduzidas; }
}

package br.com.cloudtech.monitoramento.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

/**
 * Máquina industrial monitorada (tabela "maquinas").
 */
@Entity
@Table(name = "maquinas")
public class Maquina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome da máquina é obrigatório")
    private String nome;

    @NotBlank(message = "O tipo da máquina é obrigatório")
    private String tipo;

    @NotBlank(message = "O setor é obrigatório")
    private String setor;

    /** Ex.: "em operação", "parada", "manutenção". */
    @NotBlank(message = "O status é obrigatório")
    private String status;

    public Maquina() {
    }

    public Maquina(String nome, String tipo, String setor, String status) {
        this.nome = nome;
        this.tipo = tipo;
        this.setor = setor;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

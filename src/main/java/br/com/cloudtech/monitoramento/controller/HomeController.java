package br.com.cloudtech.monitoramento.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @Value("${app.versao}")
    private String versao;

    /** GET / : página inicial. */
    @GetMapping("/")
    public Map<String, String> paginaInicial() {
        return Map.of("mensagem", "Bem-vindo ao sistema de monitoramento de máquinas industriais da CloudTech Solutions");
    }

    /** GET /status : verifica se a aplicação está online. */
    @GetMapping("/status")
    public Map<String, String> status() {
        return Map.of(
                "status", "online",
                "mensagem", "Aplicação de monitoramento em execução");
    }

    /** GET /versao : versão da aplicação (vem do application.properties). */
    @GetMapping("/versao")
    public Map<String, String> versao() {
        return Map.of("versao", versao);
    }
}

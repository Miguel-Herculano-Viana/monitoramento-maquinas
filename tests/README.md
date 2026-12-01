# Pasta tests/

- **Testes automatizados (JUnit 5 + MockMvc):** ficam em `src/test/java/...` porque é a pasta que o Maven
  usa por padrão (`mvn test`). Classe: `MonitoramentoApiTests`.
- **Testes manuais (Thunder Client):** o arquivo [`requests.http`](requests.http) lista todas as requisições
  (GET, POST, PUT e DELETE) para reproduzir no Thunder Client ou no REST Client do VS Code.
  Para testar a API publicada, troque `@base` pela URL do Railway.

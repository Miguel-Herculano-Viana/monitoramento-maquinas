# Monitoramento de Máquinas – API REST

API REST em **Java 21 + Spring Boot 3** para monitorar máquinas industriais (cadastro, status e histórico de produção e consumo) da CloudTech Solutions.
Projeto da Situação de Aprendizagem de Backend, DevOps e Computação em Nuvem (SENAI Roberto Mange).

## Tecnologias

- Java 21, Spring Boot 3.3 (Web, Data JPA, Validation)
- Banco H2 em memória (os dados voltam ao estado inicial quando a aplicação reinicia)
- JUnit 5 + MockMvc (testes automatizados)
- Maven
- GitHub Actions (integração contínua)
- Docker + Railway (deploy)

## Como executar localmente

Requisitos: JDK 21 e Maven 3.9+.

```bash
git clone <URL-DO-REPOSITORIO>
cd monitoramento-maquinas
mvn spring-boot:run
```

A API sobe em `http://localhost:8080`.

## Como executar os testes

```bash
mvn test
```

Os testes automatizados ficam em `src/test/java`. As requisições para testes manuais (Thunder Client / REST Client) estão em `tests/requests.http`.

## Endpoints

| Método | Endpoint | Funcionalidade |
|---|---|---|
| GET | `/` | Mensagem de boas-vindas |
| GET | `/status` | Verifica se a aplicação está online |
| GET | `/versao` | Versão da aplicação |
| GET | `/maquinas` | Lista as máquinas |
| GET | `/maquinas/{id}` | Consulta uma máquina (404 se não existir) |
| POST | `/maquinas/cadastro` | Cadastra uma máquina (201) |
| PUT | `/maquinas/{id}` | Atualiza uma máquina |
| DELETE | `/maquinas/{id}` | Remove uma máquina (204) |
| GET | `/producao` | Consulta produção e consumo (filtro opcional `?maquinaId=`) |
| POST | `/producao` | Registra produção (201) |
| PUT | `/producao/{id}` | Atualiza um registro de produção |
| DELETE | `/producao/{id}` | Remove um registro de produção (204) |

Detalhes e exemplos em [docs/ENDPOINTS.md](docs/ENDPOINTS.md).

## Estrutura

```
src/main/java/br/com/cloudtech/monitoramento
  controller/   endpoints REST
  models/       entidades Maquina e Producao
  repository/   acesso ao banco (Spring Data JPA)
  config/       carga de dados de exemplo
src/test/java   testes JUnit 5 + MockMvc
tests/          requisições para testes manuais
.github/workflows/pipeline.yml   pipeline de CI
Dockerfile      imagem usada no deploy
```

## Fluxo de branches

- `main`: versão estável, publicada no Railway
- `develop`: integração
- `feature/*`: novas funcionalidades, integradas por Pull Request

## Integração contínua

A cada push ou pull request para `main` e `develop`, o GitHub Actions baixa o código, configura o Java 21, instala as dependências, compila, executa os testes e gera o `.jar`.

## Aplicação publicada

https://monitoramento-maquinas-production.up.railway.app

# Documentação dos endpoints – Monitoramento de Máquinas

URL base (produção): `https://monitoramento-maquinas-production.up.railway.app`  
URL base (local): `http://localhost:8080`

## Modelos

**Maquina**: `id`, `nome`, `tipo`, `setor`, `status` (nome, tipo, setor e status são obrigatórios)

**Producao**: `id`, `maquinaId`, `consumoKw` (≥ 0), `horarioAcionamento` (formato `HH:mm`), `pecasProduzidas` (≥ 0). Todos obrigatórios.

## Sistema

| Método | Rota | Resposta |
|---|---|---|
| GET | `/` | 200 `{"mensagem": "Bem-vindo ao sistema de monitoramento de máquinas industriais da CloudTech Solutions"}` |
| GET | `/status` | 200 `{"status": "online", "mensagem": "Aplicação de monitoramento em execução"}` |
| GET | `/versao` | 200 `{"versao": "1.0.0"}` |

## Máquinas

| Método | Rota | Descrição | Códigos |
|---|---|---|---|
| GET | `/maquinas` | Lista as máquinas | 200 |
| GET | `/maquinas/{id}` | Consulta por id | 200, 404 |
| POST | `/maquinas/cadastro` | Cadastra máquina | 201, 400 |
| PUT | `/maquinas/{id}` | Atualiza máquina | 200, 400, 404 |
| DELETE | `/maquinas/{id}` | Remove a máquina e seu histórico | 204, 404 |

Exemplo (POST `/maquinas/cadastro`):
```json
{
  "nome": "Máquina CNC 03",
  "tipo": "CNC",
  "setor": "Usinagem",
  "status": "em operação"
}
```

## Produção e consumo

| Método | Rota | Descrição | Códigos |
|---|---|---|---|
| GET | `/producao` | Lista os registros (opcional `?maquinaId=1`) | 200 |
| POST | `/producao` | Registra produção | 201, 400 (dados inválidos ou máquina inexistente) |
| PUT | `/producao/{id}` | Atualiza registro | 200, 400, 404 |
| DELETE | `/producao/{id}` | Remove registro | 204, 404 |

Exemplo (POST `/producao`):
```json
{
  "maquinaId": 1,
  "consumoKw": 12.5,
  "horarioAcionamento": "08:30",
  "pecasProduzidas": 150
}
```

## Erros

Recursos inexistentes retornam 404 com `{"erro": "Máquina não encontrada: <id>"}`. Dados inválidos retornam 400.

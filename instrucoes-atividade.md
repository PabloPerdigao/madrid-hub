# Atividade prática — Madrid Hub
## Desenvolvendo uma API REST com Java e Quarkus

**Tema:** Real Madrid CF  
**Tecnologias:** Java, Quarkus, Maven, PostgreSQL, Hibernate ORM, Panache, Flyway, REST Client, MicroProfile Fault Tolerance, OpenAPI, Keycloak, JWT, JUnit, Rest Assured, Docker e ferramentas de observabilidade.

---

## 1. Contextualização

Imagine que você foi contratado para desenvolver o **Madrid Hub**, uma aplicação responsável por centralizar informações sobre o elenco e as partidas do Real Madrid.

A aplicação deverá disponibilizar serviços REST para cadastrar jogadores, consultar informações, acompanhar partidas e consumir informações de serviços externos.

Ao longo do desenvolvimento, você deverá aplicar os conceitos estudados durante o curso de Java com Quarkus, evoluindo gradualmente a arquitetura da aplicação.

## 2. Requisitos gerais

A aplicação deverá trabalhar inicialmente com três entidades principais:

- **Jogador:** informações dos atletas do elenco.
- **Partida:** informações sobre os jogos disputados.
- **Estatística:** dados relacionados ao desempenho dos jogadores.

Sugestão de atributos:

| Entidade | Atributos |
|---|---|
| Jogador | ID, nome, nacionalidade, posição, número da camisa |
| Partida | ID, adversário, competição, data, placar |
| Estatística | ID, gols, assistências, minutos jogados |

Os dados podem ser fictícios ou cadastrados manualmente. Não é necessário utilizar informações atualizadas do elenco real.

---

# NÍVEL 1 — Fundamentos e estrutura da aplicação

**Dificuldade: básica**

Objetivo: construir a estrutura inicial da aplicação e disponibilizar os primeiros serviços REST.

### Missão 01 — Inicialização do projeto

Crie um projeto Quarkus chamado `madrid-hub`.

O projeto deverá utilizar Maven e possuir uma estrutura organizada para separar recursos REST, entidades, serviços e objetos de transferência de dados.

Requisitos:
- Utilizar Java e Quarkus.
- Configurar as dependências necessárias no `pom.xml`.
- Organizar os pacotes da aplicação.
- Identificar a finalidade do `application.properties`.
- Configurar o nome da aplicação e a porta HTTP, quando necessário.

### Missão 02 — Cadastro de jogadores

Implemente os primeiros endpoints REST para gerenciamento dos jogadores.

Disponibilize operações para:

- Cadastrar um jogador.
- Consultar todos os jogadores.
- Consultar um jogador pelo ID.
- Atualizar informações de um jogador.
- Excluir um jogador.

Requisitos:
- Utilizar as anotações JAX-RS estudadas.
- Trabalhar com métodos HTTP adequados.
- Utilizar parâmetros de caminho e de consulta quando necessário.
- Retornar códigos HTTP coerentes com cada operação.
- Organizar os dados recebidos utilizando DTOs.

### Missão 03 — Documentação da API

Disponibilize a documentação dos serviços REST criados.

Requisitos:
- Utilizar a extensão SmallRye OpenAPI.
- Documentar as operações e suas respectivas respostas.
- Utilizar anotações como `@Operation`, `@APIResponse` e `@Schema`.
- Verificar a documentação por meio do Swagger UI.

**Critério de conclusão:** a API deverá permitir cadastrar, consultar, atualizar e excluir jogadores, além de disponibilizar sua documentação.

---

# NÍVEL 2 — Persistência e integração entre serviços

**Dificuldade: intermediária**

Objetivo: substituir os dados temporários por persistência real e integrar a aplicação a outros serviços.

### Missão 04 — Persistência com PostgreSQL e Hibernate ORM

Configure o banco de dados PostgreSQL para armazenar os jogadores cadastrados.

Requisitos:
- Configurar a conexão no `application.properties`.
- Utilizar Hibernate ORM.
- Mapear a entidade Jogador.
- Definir a chave primária e os relacionamentos necessários.
- Implementar as operações de persistência.
- Utilizar `@Transactional` nas operações que modificam os dados.

### Missão 05 — Simplificando a persistência com Panache

Refatore as operações de persistência utilizando Hibernate ORM com Panache.

Requisitos:
- Adaptar a entidade Jogador para utilizar Panache.
- Implementar consultas e operações de persistência.
- Experimentar os estilos Active Record e Repository.
- Comparar a implementação com a versão anterior.

O objetivo é identificar quais responsabilidades continuam pertencendo ao Hibernate e quais operações são simplificadas pelo Panache.

### Missão 06 — Versionamento do banco com Flyway

Imagine que o Madrid Hub já está em funcionamento e precisa receber novas funcionalidades sem perder os dados cadastrados.

Implemente o controle de alterações do banco utilizando Flyway.

Requisitos:
- Adicionar e configurar a extensão Flyway.
- Criar a estrutura de diretórios de migração.
- Criar uma migração inicial para as tabelas da aplicação.
- Criar uma nova migração adicionando um campo à entidade Jogador.
- Configurar o Hibernate para não gerenciar automaticamente as alterações do schema.
- Verificar o histórico de migrações executadas.

### Missão 07 — Integração com serviço REST externo

A aplicação deverá consultar informações externas relacionadas ao futebol.

Implemente uma integração utilizando REST Client.

Sugestão: consumir uma API pública de futebol que disponibilize informações sobre competições, clubes ou partidas.

Requisitos:
- Criar uma interface de serviço REST.
- Utilizar `@RegisterRestClient`.
- Configurar a URL-base no `application.properties`.
- Injetar o cliente utilizando `@RestClient`.
- Criar um endpoint próprio para disponibilizar os dados recebidos.

**Critério de conclusão:** os jogadores deverão estar armazenados no PostgreSQL, o histórico de alterações do banco deverá ser controlado pelo Flyway e a aplicação deverá conseguir consumir um serviço externo.

---

# NÍVEL 3 — Resiliência, segurança e observabilidade

**Dificuldade: intermediária a avançada**

Objetivo: preparar a aplicação para situações reais de falha, controle de acesso e acompanhamento do funcionamento.

### Missão 08 — Tolerância a falhas

Imagine que o serviço externo utilizado para consultar partidas fique indisponível ou demore muito para responder.

A aplicação não deverá depender exclusivamente da disponibilidade desse serviço.

Implemente mecanismos de tolerância a falhas no cliente REST.

Requisitos:
- Utilizar `@Timeout`.
- Implementar novas tentativas com `@Retry`.
- Definir um comportamento alternativo com `@Fallback`.
- Experimentar o comportamento de `@CircuitBreaker`.
- Avaliar a utilização de `@Bulkhead`.

Crie situações controladas para simular lentidão, indisponibilidade e falhas na comunicação.

### Missão 09 — Verificação da saúde da aplicação

Disponibilize mecanismos para verificar se o Madrid Hub está funcionando corretamente.

Requisitos:
- Utilizar SmallRye Health.
- Implementar verificações personalizadas.
- Identificar a diferença entre liveness e readiness.
- Verificar os endpoints de saúde disponibilizados pelo Quarkus.

### Missão 10 — Autenticação e autorização com Keycloak

A aplicação deverá possuir controle de acesso para impedir que qualquer usuário realize operações administrativas.

Defina dois perfis:

- **Usuário:** pode consultar jogadores e partidas.
- **Administrador:** pode cadastrar, atualizar e excluir informações.

Requisitos:
- Configurar o Keycloak.
- Criar um realm para o Madrid Hub.
- Criar usuários e atribuir papéis.
- Configurar a extensão OIDC no Quarkus.
- Trabalhar com autenticação baseada em JWT.
- Proteger endpoints utilizando anotações de segurança.
- Testar o acesso com usuários de diferentes permissões.

### Missão 11 — Rastreamento distribuído

Imagine que uma requisição recebida pelo Madrid Hub precise consultar um serviço externo antes de devolver a resposta.

Você deverá conseguir acompanhar o caminho dessa requisição.

Requisitos:
- Utilizar OpenTelemetry.
- Configurar a exportação de traces.
- Integrar a aplicação ao Jaeger.
- Realizar requisições aos endpoints.
- Identificar os traces gerados e analisar o tempo de execução das operações.

### Missão 12 — Monitoramento com métricas

Implemente o monitoramento da aplicação utilizando Micrometer e Prometheus.

Requisitos:
- Configurar a extensão Micrometer com o registro Prometheus.
- Disponibilizar o endpoint de métricas.
- Configurar o Prometheus para coletar as métricas da aplicação.
- Visualizar as informações no Grafana.
- Identificar métricas relacionadas às requisições HTTP e ao funcionamento da aplicação.

**Critério de conclusão:** a aplicação deverá possuir verificações de saúde, proteção de endpoints, mecanismos de resiliência e ferramentas para acompanhar sua execução.

---

# NÍVEL 4 — Testes e qualidade da aplicação

**Dificuldade: avançada**

Objetivo: validar o comportamento da aplicação e verificar se suas funcionalidades continuam funcionando após alterações.

### Missão 13 — Testes automatizados com JUnit e Rest Assured

Implemente testes automatizados para os serviços REST de jogadores.

Crie cenários para:

- Consultar todos os jogadores.
- Consultar um jogador existente.
- Consultar um jogador inexistente.
- Cadastrar um novo jogador.
- Atualizar um jogador.
- Excluir um jogador.

Requisitos:
- Utilizar JUnit 5.
- Utilizar `@QuarkusTest`.
- Realizar requisições HTTP com Rest Assured.
- Validar códigos de resposta.
- Validar os dados retornados pela API.

### Missão 14 — Simulação de serviços externos com Mock

Os testes não deverão depender da disponibilidade da API externa de futebol.

Crie uma implementação simulada para substituir o cliente externo durante os testes.

Requisitos:
- Criar uma classe Mock.
- Retornar dados previamente definidos.
- Substituir a dependência real durante os testes.
- Validar o comportamento do endpoint que consulta os dados externos.

### Missão 15 — Testes de integração

Agora, valide o comportamento da aplicação empacotada.

Requisitos:
- Utilizar `@QuarkusIntegrationTest`.
- Criar uma classe de teste de integração.
- Reaproveitar os cenários de teste desenvolvidos anteriormente.
- Executar os testes no artefato produzido pelo processo de build.
- Conhecer a diferença entre os testes com `@QuarkusTest` e `@QuarkusIntegrationTest`.

### Missão 16 — Execução com Docker

Prepare o ambiente para executar a aplicação e seus serviços auxiliares utilizando containers.

Requisitos:
- Criar ou adaptar um Docker Compose.
- Disponibilizar PostgreSQL.
- Disponibilizar Keycloak.
- Disponibilizar Jaeger, Prometheus e Grafana.
- Verificar o mapeamento das portas.
- Testar a comunicação entre a aplicação e os containers.

**Critério de conclusão:** os principais endpoints deverão possuir testes automatizados, os serviços externos deverão ser simulados nos testes apropriados e a aplicação deverá conseguir ser executada em um ambiente baseado em containers.

---

# 3. Desafio final — Madrid Hub em funcionamento

Depois de concluir os quatro níveis, faça uma demonstração da aplicação.

O cenário deverá contemplar:

1. Um administrador autenticado cadastra um jogador.
2. O jogador é persistido no PostgreSQL.
3. A operação é registrada pelo Flyway quando envolver uma alteração estrutural do banco.
4. Um usuário autenticado consulta as informações do jogador.
5. A aplicação consome informações de um serviço externo.
6. Uma falha simulada no serviço externo aciona os mecanismos de resiliência.
7. Os endpoints protegidos impedem operações não autorizadas.
8. As requisições podem ser acompanhadas pelo Jaeger.
9. As métricas podem ser consultadas pelo Prometheus e visualizadas no Grafana.
10. Os testes automatizados validam os principais comportamentos da aplicação.

---

# 4. Orientações para execução

- Desenvolva as missões na ordem apresentada.
- Não é necessário concluir todas as missões em um único dia.
- Consulte a documentação oficial do Quarkus quando necessário.
- Utilize os conceitos estudados durante o curso, evitando adicionar tecnologias sem necessidade.
- Pesquise soluções quando encontrar dificuldades, mas procure compreender o motivo de cada implementação.
- Registre no README as principais decisões, dificuldades encontradas e aprendizados.
- Não deixe de testar cada funcionalidade antes de avançar para a próxima missão.

## 5. Resultado esperado

Ao concluir a atividade, você terá desenvolvido uma API REST utilizando Java e Quarkus, passando por diferentes etapas de construção de uma aplicação backend:

**Estruturação → Serviços REST → Persistência → Integração → Resiliência → Segurança → Observabilidade → Testes → Containerização.**

O objetivo não é apenas reproduzir o código das aulas, mas conseguir identificar quando utilizar cada tecnologia, qual problema ela resolve e como as diferentes partes de uma aplicação backend trabalham em conjunto.
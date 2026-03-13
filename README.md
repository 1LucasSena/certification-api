# 🎓 Certification API

<div align="center">

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.3-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Docker](https://img.shields.io/badge/Docker-Containerized-2496ED)
![Status](https://img.shields.io/badge/status-em%20desenvolvimento-success)

</div>

Uma API robusta e escalável desenvolvida em **Java** com **Spring Boot** para gestão de certificações online.  
O sistema permite que alunos realizem testes técnicos, validem conhecimentos em tecnologias específicas e acompanhem sua posição em um **ranking global de desempenho**.

---

## 📝 Sobre o projeto

Este projeto foi desenvolvido originalmente durante o evento **NLW Expert – Trilha Java**, da **Rocketseat**.

Além da implementação base do evento, esta versão foi adaptada e evoluída com melhorias técnicas, modernização do stack e refatorações voltadas para robustez, organização e escalabilidade.

---

## 🚀 Evoluções implementadas

Esta versão foi atualizada e otimizada com os seguintes pontos:

- Upgrade para **Java 21**
- Migração para **Spring Boot 4.0.3**
- Melhoria na serialização JSON com uso de `@JsonManagedReference` e `@JsonIgnore`
- Refatoração dos controllers com `ResponseEntity`
- Estruturação de tratamento de erros com exceções customizadas
- Melhor organização para respostas da API
- Otimização da lógica de elegibilidade e processamento de certificações

---

## ⚙️ Funcionalidades

- ✅ Validação de elegibilidade do estudante
- ✅ Bloqueio de repetição de certificação já concluída
- ✅ Correção automática de respostas
- ✅ Cálculo de nota em tempo real
- ✅ Cadastro e persistência de novos estudantes
- ✅ Ranking global com os **Top 10 melhores desempenhos**

---

## 🛠️ Tecnologias utilizadas

- **Java 21**
- **Spring Boot 4.0.3**
- **Spring Data JPA**
- **PostgreSQL**
- **Docker / Docker Compose**
- **Lombok**
- **Jackson**
- **Maven**

---

## 📂 Estrutura da aplicação

A API foi construída com foco em organização e separação de responsabilidades, contemplando:

- **Controllers** para exposição dos endpoints
- **Entities** para modelagem do domínio
- **Repositories** para persistência com JPA
- **DTOs** para transporte de dados
- **Exceptions** para tratamento customizado de erros
- **Services** para centralização das regras de negócio

---

## 🔧 Como executar o projeto

### Pré-requisitos

Antes de começar, você precisa ter instalado na sua máquina:

- **Java 21+**
- **Maven 3.x**
- **Docker**
- **Docker Compose**

### Passo a passo

#### 1. Clone o repositório

```bash
git clone https://github.com/1LucasSena/certification-api.git
cd certification-api
```

#### 2. Suba o banco de dados

```bash
docker-compose up -d
```

#### 3. Execute a aplicação

```bash
mvn spring-boot:run
```

---

## 📌 Endpoints principais

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `POST` | `/students/verifyIfHasCertification` | Verifica se o aluno já possui a certificação |
| `POST` | `/students/certification/answer` | Envia as respostas e processa a nota |
| `GET` | `/ranking/top10` | Retorna o ranking com os 10 melhores alunos |

---

## 💡 Regras de negócio principais

- Um aluno não pode repetir uma certificação já conquistada
- O sistema valida automaticamente as respostas enviadas
- A pontuação é calculada com base nas respostas corretas
- O ranking considera os estudantes com melhor desempenho geral

---

## 🧪 Possíveis melhorias futuras

- Autenticação com JWT
- Documentação com Swagger/OpenAPI
- Testes unitários e de integração
- Paginação no ranking
- Histórico completo de certificações por aluno
- Deploy em ambiente cloud

---

## 👨‍💻 Autor

Desenvolvido por **Lucas Sena (Sena)** 🚀

Se este projeto foi útil para você, considere deixar uma ⭐ no repositório.

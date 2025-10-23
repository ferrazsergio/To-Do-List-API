# 📝 To-Do List API (Gerenciador de Tarefas)

Projeto desenvolvido como parte dos meus estudos com **Spring Boot**, com o objetivo de construir uma **API RESTful completa** para o gerenciamento de tarefas.  
Este projeto cobre o ciclo completo de uma aplicação **CRUD** (Create, Read, Update, Delete), praticando desde a modelagem de entidades até o tratamento global de exceções.

---

## 🚀 Objetivo

Criar uma API simples e funcional para gerenciar uma lista de tarefas, aplicando boas práticas de desenvolvimento com Spring Boot, JPA e REST.

---

## 🧠 Conceitos Praticados

- Configuração de um projeto Spring Boot
- Injeção de dependências (`@Service`, `@Repository`)
- Criação de API REST com Spring MVC (`@RestController`, `@GetMapping`, `@PostMapping`, etc.)
- Mapeamento de entidades com JPA/Hibernate (`@Entity`, `@Id`, `@GeneratedValue`)
- Banco de dados em memória H2
- Validação de dados de entrada (`DTOs`, `jakarta.validation`)
- Tratamento global de exceções (`@ControllerAdvice`)
- Boas práticas de design de API e DTOs

---

## ⚙️ Tecnologias Utilizadas

| Tecnologia | Descrição |
|------------|-----------|
| Java 17+ | Linguagem principal |
| Spring Boot 3.x | Framework principal |
| Spring Web | Criação dos endpoints REST |
| Spring Data JPA | Integração com banco de dados |
| H2 Database | Banco de dados em memória |
| Lombok | Redução de boilerplate |
| Jakarta Validation | Validação de dados de entrada |
| Maven | Gerenciamento de dependências |

---

## 📜 Requisitos Funcionais (RFs)

**RF001:** Cadastro de nova tarefa, com:
- `id` (identificador único)
- `title` (texto, obrigatório)
- `description` (texto, opcional)
- `status` (ex: `"PENDENTE"`, `"EM_ANDAMENTO"`, `"CONCLUÍDA"`)
- `createdAt` (data e hora)

**RF002:** Listagem de todas as tarefas.  
**RF003:** Busca de uma tarefa específica pelo seu `id`.  
**RF004:** Atualização completa de uma tarefa (título, descrição e status).  
**RF005:** Exclusão de uma tarefa pelo seu `id`.

---

## 🧾 Requisitos Não-Funcionais (RNFs)

**RNF001:** API RESTful, utilizando corretamente os verbos HTTP: `POST`, `GET`, `PUT`, `DELETE`.  
**RNF002:** Banco de dados H2 em memória para facilitar desenvolvimento e testes.  
**RNF003:** Validação de dados de entrada. Se algum campo obrigatório estiver ausente, retornar **HTTP 400 (Bad Request)** com mensagem clara.  
**RNF004:** Se uma tarefa não for encontrada pelo `id`, retornar **HTTP 404 (Not Found)**.

---

## 🧰 Endpoints da API

| Método | Endpoint | Descrição |
|--------|---------|-----------|
| POST   | `/tasks` | Cria uma nova tarefa |
| GET    | `/tasks` | Lista todas as tarefas |
| GET    | `/tasks/{id}` | Busca uma tarefa por ID |
| PUT    | `/tasks/{id}` | Atualiza uma tarefa existente |
| DELETE | `/tasks/{id}` | Remove uma tarefa por ID |

---

## 💡 Dica de Mundo Real

- `CreateTaskDTO`: usado para receber dados do cliente (não contém `id` nem `createdAt`)
- `TaskResponseDTO`: usado para retornar dados ao cliente (com `id`, `status`, `createdAt`)

---
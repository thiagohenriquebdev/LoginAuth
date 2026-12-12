# 🔐 LoginAuth — API de Autenticação

API REST de **cadastro, login e controle de acesso** de usuários com **Spring Boot e Spring Security**. O objetivo é autenticar com **JWT** e liberar rotas de acordo com o grupo do usuário (`ADM` ou `DEV`).

O projeto segue a mesma organização do meu [Gestor de Barbearia](https://github.com/thiagohenriquebdev/BarbeariaAPI-Arquitetura-DDD-): **camadas inspiradas em DDD**, com o domínio separado da infraestrutura.

![Java](https://img.shields.io/badge/Java_25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

> 🚧 **Em desenvolvimento.** O projeto está sendo construído em commits pequenos. Acompanhe o progresso no [roadmap](#-roadmap).

---

## 🎯 Objetivo

- Cadastrar usuários com **senha criptografada**.
- Fazer login e devolver um **token JWT**.
- **Manter o usuário conectado** mesmo depois de fechar o navegador, por um período definido ("lembrar de mim"), usando um **refresh token em cookie**.
- Proteger as rotas da API exigindo o token.
- Liberar ou bloquear rotas de acordo com o **grupo** do usuário (`ADM` ou `DEV`).

---

## ✅ O que já existe

- **Estrutura em camadas** `domain` / `application`.
- **Entidade `Usuario`** no domínio, com nome, senha e grupo de acesso.
- **`UsuarioId`** como *value object* (record com UUID gerado automaticamente e validação de não nulo).
- **Enum `Grupo`** com os perfis `ADM` e `DEV`.
- **Interface `UsuarioRepository`** no domínio (`findAll`, `findById`, `salvar`, `remover`). A implementação com JPA fica na infraestrutura.
- **DTO `UsuarioRequest`** (record) com `username`, `password` e `grupo`.

---

## 🧱 Arquitetura

```
src/main/java/com/loginAuth
├── domain                  # Regras de negócio — sem dependência de framework
│   ├── model               # Usuario, UsuarioId
│   ├── enums               # Grupo (ADM, DEV)
│   └── repository          # UsuarioRepository (interface)
├── application             # Casos de uso e DTOs
│   └── dto                 # UsuarioRequest
└── infrastructure          # (próximos commits) JPA, segurança e controllers
```

---

## 🍪 Sessão persistente ("lembrar de mim") — planejado

O login vai gerar **dois tokens**:

| Token | Onde fica | Validade | Para quê |
|---|---|---|---|
| **Access token** (JWT) | Header `Authorization: Bearer ...` | Curta (ex.: 15 min) | Acessar as rotas protegidas |
| **Refresh token** | Cookie `HttpOnly`, `Secure`, `SameSite=Strict` | Longa (ex.: 7 dias) | Gerar um novo access token sem pedir login de novo |

**Fluxo:**

```
1. POST /auth/login     → devolve o access token + grava o refresh token em cookie (Max-Age = 7 dias)
2. Access token expira  → o front chama POST /auth/refresh
3. POST /auth/refresh   → lê o cookie, valida o refresh token e devolve um novo access token
4. POST /auth/logout    → invalida o refresh token e apaga o cookie (Max-Age = 0)
```

Como o cookie tem `Max-Age`, ele **continua salvo depois que o navegador é fechado**, e o usuário segue conectado até o prazo acabar ou até fazer logout. Com `HttpOnly`, o JavaScript da página não consegue ler o cookie, o que protege o token contra ataques XSS.

---

## 🗺️ Roadmap

- [x] Estrutura inicial em camadas, entidade `Usuario` e grupos de acesso
- [ ] Criptografia de senha com `PasswordEncoder` (BCrypt)
- [ ] Persistência com JPA e banco de dados
- [ ] Endpoint de cadastro — `POST /auth/register`
- [ ] Endpoint de login — `POST /auth/login`, retornando o JWT
- [ ] Filtro de autenticação que valida o token em cada requisição
- [ ] Rotas protegidas por grupo (`ADM` / `DEV`)
- [ ] Sessão persistente com refresh token em cookie `HttpOnly` — `POST /auth/refresh`
- [ ] Logout invalidando o refresh token — `POST /auth/logout`
- [ ] Tratamento global de exceções (`401`, `403`, `404`)
- [ ] Bean Validation nos requests
- [ ] Testes com JUnit 5 e Mockito

---

## 👨‍💻 Autor

**Thiago Henrique** — estudante de Ciência da Computação (UNIP), focado em Back-end Java.

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/thiagohenriquedev)
[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/thiagohenriquebdev)

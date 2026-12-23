# 🔐 LoginAuth — API de Autenticação

API REST de **login e controle de acesso** com **Spring Boot e Spring Security**. Os usuários ficam no **MySQL**, a senha é verificada com **BCrypt** e cada rota é liberada de acordo com o **grupo** do usuário (`ADM` ou `DEVELOPER`).

O projeto é construído em **duas fases**:

1. **Fase 1 — Sessão (atual):** autenticação com sessão HTTP e cookie `JSESSIONID`. O objetivo é deixar todo o fluxo funcionando e testado: cadastro, login, logout e rotas por grupo.
2. **Fase 2 — JWT:** com a base validada, trocar a sessão por **JWT (stateless)** com **refresh token em cookie** para manter o usuário conectado.

![Java](https://img.shields.io/badge/Java_25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

> 🚧 **Em desenvolvimento — Fase 1 (sessão).** Acompanhe no [roadmap](#-roadmap).

---

## ✅ O que já funciona

- **Login em JSON** em `POST /auth/login`, com um filtro próprio (`RestUsernamePasswordAuthenticationFilter`) que substitui o formulário padrão do Spring Security.
- **Cadastro de usuário** em `POST /home/usuarios` (rota pública): impede `username` repetido, salva a senha com hash BCrypt e responde `201 Created` só com `id` e `nome`, sem devolver a senha.
- **Busca de usuário por id** em `GET /home/buscar/{id}`.
- **Bean Validation no cadastro:** `username` e `password` obrigatórios, e senha com no mínimo 6 caracteres.
- **Erro de login em JSON:** usuário ou senha incorretos devolvem `401 Unauthorized` com uma mensagem única, sem revelar qual dos dois está errado.
- **Camadas inspiradas em DDD:** o `User` do domínio é separado da `UserEntity` (JPA), com casos de uso, mapper e interface de repositório no domínio.
- **Usuários no MySQL:** a entidade `UserEntity` implementa `UserDetails`, e o `UserDetailsService` busca o usuário por `username` com Spring Data JPA.
- **Senha com BCrypt:** o `AuthenticationManager` compara a senha enviada com o hash salvo no banco.
- **Grupos de acesso:** o enum `Grupo` (`ADM`, `DEVELOPER`) vira a autoridade do usuário (`GrantedAuthority`).
- **Rotas protegidas:** só o login e o cadastro são públicos. As outras exigem login, e o `@EnableMethodSecurity` permite restringir rotas por grupo com `@PreAuthorize`.
- **Usuário inicial:** um `CommandLineRunner` cria um usuário de desenvolvimento quando o banco está vazio.

---

## 🔄 Como funciona o login (Fase 1)

```
1. POST /auth/login  { "username": "...", "password": "..." }
2. RestUsernamePasswordAuthenticationFilter lê o JSON
3. AuthenticationManager → UserDetailsService busca o usuário no MySQL
4. BCrypt compara a senha com o hash salvo
5. Sucesso → 200 OK + cookie JSESSIONID (sessão no servidor)
6. Próximas requisições enviam o cookie → o Spring reconhece o usuário logado
```

---

## 🔗 Endpoints

| Método | Rota | Acesso | Descrição |
|---|---|---|---|
| `POST` | `/auth/login` | Público | Login com `username` e `password` em JSON |
| `POST` | `/home/usuarios` | Público | Cadastra um usuário (`201 Created`) |
| `GET` | `/home/buscar/{id}` | Logado | Busca um usuário pelo id |
| `GET` | `/home` | Logado | Mensagem de boas-vindas com o id do usuário |
| `GET` | `/home/developer` | Grupo `DEVELOPER` | Rota de exemplo restrita por grupo |

**Exemplo de cadastro:**

```json
POST /home/usuarios
{
  "username": "maria",
  "password": "senha123"
}
```

Resposta → `201 Created`

```json
{
  "id": "3f2a9c1e-5b7d-4e8a-9c21-7d4e5f6a8b90",
  "nome": "maria"
}
```

**Exemplo de login:**

```json
POST /auth/login
{
  "username": "seu_usuario",
  "password": "sua_senha"
}
```

Com usuário ou senha incorretos → `401 Unauthorized`

```json
{
  "status": 401,
  "mensagem": "Usuario ou senha incorretos"
}
```

---

## 🧱 Estrutura

```
src/main/java/com/loginAuth
├── domain                  # Regras e contratos, sem Spring e sem JPA
│   ├── model               # User, UserId
│   ├── enums               # Grupo (ADM, DEVELOPER)
│   ├── exception           # DomainException
│   └── repository          # UserRepository (interface)
├── application             # Casos de uso
│   ├── usecases            # CadastrarUsuario, BuscarPorId
│   ├── dto                 # UserRequest, UserResponse
│   ├── security            # PasswordHasher (interface)
│   └── exception           # ApplicationException
└── infrastructure          # Detalhes técnicos
    ├── entity              # UserEntity (JPA, implementa UserDetails)
    ├── mapper              # UserMapper (domínio ↔ entidade)
    ├── repository          # UserRepositoryEmpl e UsuarioJpaRepository (Spring Data JPA)
    ├── exception           # InfrastructureException
    └── web
        ├── http            # UserResource
        ├── exception       # GlobalExceptionHandle
        └── security        # SecurityConfig, filtro de login em JSON, LoginFailureHandler,
                            # UserDetailsService, BCryptPasswordHasher
```

---

## 🗄️ Banco de dados

| Tabela | Colunas | Observação |
|---|---|---|
| `usuario` | `id` (UUID, PK), `username` (único), `password` (hash BCrypt), `grupo` (`ADM`/`DEVELOPER`) | A senha nunca é salva em texto puro |

Na Fase 2 entra a tabela `refresh_token` (`token`, `usuario_id`, `expira_em`, `revogado`), com relação 1:N com `usuario`.

---

## ▶️ Como rodar

**Pré-requisitos:** Java 25 e MySQL rodando na porta `3307` com um banco chamado `auth`.

```bash
git clone https://github.com/thiagohenriquebdev/LoginAuth.git
cd LoginAuth

# Ajuste usuário e senha do MySQL em src/main/resources/application.properties

./mvnw spring-boot:run        # Linux/Mac
mvnw.cmd spring-boot:run      # Windows
```

A API sobe em `http://localhost:8080`. A tabela é criada automaticamente (`ddl-auto=update`).

---

## 🗺️ Roadmap

### Fase 1 — Sessão

- [x] Entidade `UserEntity` com `UserDetails`, persistida no MySQL
- [x] Senha com BCrypt
- [x] Login em JSON em `POST /auth/login`
- [x] Grupos de acesso como autoridades e `@EnableMethodSecurity`
- [x] Cadastro de usuário — `POST /home/usuarios`
- [x] Busca de usuário por id — `GET /home/buscar/{id}`
- [x] Domínio separado das entidades JPA, com casos de uso e mapper
- [x] Bean Validation no cadastro
- [x] `401` em JSON quando o login falha
- [ ] Definir o grupo do usuário no cadastro (hoje todo usuário novo entra como `DEVELOPER`)
- [ ] Logout — `POST /auth/logout` (invalida a sessão)
- [ ] Respostas em JSON para acesso sem login (`401`) e sem permissão (`403`)
- [ ] "Lembrar de mim" com `rememberMe()` (cookie de longa duração)
- [ ] Padronizar as respostas de erro em JSON (hoje o handler global devolve texto)
- [ ] Testes com JUnit 5, Mockito e `spring-security-test`

### Fase 2 — JWT

- [ ] Gerar o **access token JWT** no login (validade curta, ex.: 15 min)
- [ ] Filtro que valida o token no header `Authorization: Bearer ...`
- [ ] API **stateless** (`SessionCreationPolicy.STATELESS`)
- [ ] **Refresh token em cookie** `HttpOnly`, `Secure`, `SameSite=Strict` (ex.: 7 dias) — `POST /auth/refresh`
- [ ] Tabela `refresh_token` e logout com revogação do token

---

## 👨‍💻 Autor

**Thiago Henrique** — estudante de Ciência da Computação (UNIP), focado em Back-end Java.

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/thiagohenriquedev)
[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/thiagohenriquebdev)

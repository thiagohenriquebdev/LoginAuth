# 🔐 LoginAuth — API de Autenticação

API REST de **login e controle de acesso** com **Spring Boot, Spring Security e JWT**. Os usuários ficam no **MySQL**, a senha é verificada com **BCrypt** e cada usuário tem um **perfil** de acesso (`ADMIN`, `DEVELOPER` ou `USER`).

A primeira versão usava sessão HTTP com cookie `JSESSIONID`. Com essa base funcionando, a API foi migrada para **JWT (stateless)**: o servidor não guarda sessão, e cada requisição leva o token no header `Authorization`.

![Java](https://img.shields.io/badge/Java_25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

> 🚧 **Em desenvolvimento.** Acompanhe no [roadmap](#-roadmap).

---

## ✅ O que já funciona

- **Login com JWT** em `POST /auth/login`: usuário e senha corretos devolvem um token assinado com HMAC256, válido por 12 horas.
- **Filtro de autenticação** (`SecurityFilter`): lê o token do header `Authorization`, valida a assinatura e a validade e carrega o usuário com as suas permissões. Com token inválido ou vencido, a requisição segue sem usuário logado e a rota protegida é negada.
- **API stateless** (`SessionCreationPolicy.STATELESS`), sem sessão no servidor.
- **Cadastro de usuário** em `POST /auth/register` (rota pública): impede `username` repetido, salva a senha com hash BCrypt e responde `201 Created` sem devolver a senha.
- **Perfis de acesso:** o enum `UserRole` (`ADMIN`, `DEVELOPER`, `USER`) vira a autoridade do usuário. Quem se cadastra entra sempre como `USER`, e o `ADMIN` também tem as permissões de `DEVELOPER`.
- **Rotas protegidas:** só o login e o cadastro são públicos. As outras exigem um token válido.
- **Busca de usuário por id** em `GET /auth/buscar/{id}`.
- **Bean Validation:** `username` e `password` obrigatórios, e senha com no mínimo 6 caracteres.
- **Camadas inspiradas em DDD:** o `User` do domínio é separado da `UserEntity` (JPA), com casos de uso, mapper e interface de repositório no domínio. Nenhum dos dois tem setters públicos: o objeto é criado completo pelo construtor.

---

## 🔄 Como funciona o login

```
1. POST /auth/login  { "username": "...", "password": "..." }
2. AuthenticationManager → UserDetailsService busca o usuário no MySQL
3. BCrypt compara a senha com o hash salvo
4. Sucesso → TokenService gera o JWT → 200 OK { "token": "..." }
5. Próximas requisições enviam  Authorization: Bearer <token>
6. SecurityFilter valida o token e identifica o usuário
```

---

## 🔗 Endpoints

| Método | Rota | Acesso | Descrição |
|---|---|---|---|
| `POST` | `/auth/login` | Público | Login em JSON, devolve o token JWT |
| `POST` | `/auth/register` | Público | Cadastra um usuário (`201 Created`) |
| `GET` | `/auth` | Logado | Mensagem de boas-vindas com o nome do usuário |
| `GET` | `/auth/buscar/{id}` | Logado | Busca um usuário pelo id |

**Exemplo de cadastro:**

```json
POST /auth/register
{
  "username": "maria",
  "password": "senha123"
}
```

Resposta → `201 Created`

```json
{
  "id": "3f2a9c1e-5b7d-4e8a-9c21-7d4e5f6a8b90",
  "nome": "maria",
  "role": "USER"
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

Resposta → `200 OK`

```json
{
  "token": "eyJhbGciOiJIUzI1NiIs..."
}
```

**Exemplo de rota protegida:**

```http
GET /auth
Authorization: Bearer eyJhbGciOiJIUzI1NiIs...
```

---

## 🧱 Estrutura

```
src/main/java/com/loginAuth
├── domain                  # Regras e contratos, sem Spring e sem JPA
│   ├── model               # User, UserId
│   ├── enums               # UserRole (ADMIN, DEVELOPER, USER)
│   ├── exception           # DomainException
│   └── repository          # UserRepository (interface)
├── application             # Casos de uso
│   ├── usecases            # CadastrarUsuario, BuscarPorId, ListarTodosUsuarios
│   ├── dto                 # LoginRequest, RegisterRequest, LoginResponse, UserResponse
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
        └── security        # SecurityConfig, SecurityFilter, TokenService,
                            # UserDetailsService, BCryptPasswordHasher
```

---

## 🗄️ Banco de dados

| Tabela | Colunas | Observação |
|---|---|---|
| `usuario` | `id` (UUID, PK), `username` (único), `password` (hash BCrypt), `user_role` (`ADMIN`/`DEVELOPER`/`USER`) | A senha nunca é salva em texto puro |

Com o refresh token entra a tabela `refresh_token` (`token`, `usuario_id`, `expira_em`, `revogado`), com relação 1:N com `usuario`.

---

## ▶️ Como rodar

**Pré-requisitos:** Java 25 e MySQL rodando na porta `3307` com um banco chamado `auth`.

```bash
git clone https://github.com/thiagohenriquebdev/LoginAuth.git
cd LoginAuth

# Ajuste usuário e senha do MySQL em src/main/resources/application.properties
# Defina a chave que assina o token na variável de ambiente JWT_SECRET

./mvnw spring-boot:run        # Linux/Mac
mvnw.cmd spring-boot:run      # Windows
```

A API sobe em `http://localhost:8080`. A tabela é criada automaticamente (`ddl-auto=update`).

---

## 🗺️ Roadmap

- [x] Usuário no MySQL com `UserDetails` e senha com BCrypt
- [x] Login em JSON em `POST /auth/login`
- [x] Cadastro de usuário em `POST /auth/register`, sempre com o perfil `USER`
- [x] Perfis de acesso como autoridades do Spring Security
- [x] Domínio separado das entidades JPA, com casos de uso e mapper
- [x] Geração e validação do **token JWT**
- [x] API **stateless**
- [x] Domínio e entidade sem setters públicos
- [ ] Respostas em JSON para `401` (login incorreto, sem token ou token inválido) e `403` (sem permissão)
- [ ] `409 Conflict` para `username` repetido
- [ ] Padronizar as respostas de erro em JSON (hoje o handler global devolve texto)
- [ ] Rota de listagem de usuários só para `ADMIN`, com `@PreAuthorize`
- [ ] Testes com JUnit 5, Mockito e `spring-security-test`
- [ ] Token de vida curta com **refresh token em cookie** `HttpOnly`, `Secure`, `SameSite=Strict` em `POST /auth/refresh`
- [ ] Logout com revogação do refresh token

---

## 👨‍💻 Autor

**Thiago Henrique** — estudante de Ciência da Computação (UNIP), focado em Back-end Java.

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/thiagohenriquedev)
[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/thiagohenriquebdev)

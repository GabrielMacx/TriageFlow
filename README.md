# TriageFlow

**API REST para gerenciamento de triagem e filas de atendimento hospitalar.**

O **TriageFlow** é um projeto acadêmico desenvolvido no Projeto Integrador do IFRN. Seu objetivo é simular o funcionamento de um ambiente hospitalar, permitindo o cadastro de pacientes, o registro de triagens, a classificação de risco e o gerenciamento da fila de atendimento.

O sistema utiliza como inspiração o Protocolo de Manchester para organizar a prioridade dos atendimentos, considerando a classificação de risco registrada e as regras de negócio implementadas.

## Funcionalidades

- **Gerenciamento de pacientes:** cadastro, consulta, listagem e exclusão.
- **Triagem:** registro e consulta de triagens vinculadas aos pacientes.
- **Classificação de risco:** utilização das classificações inspiradas no Protocolo de Manchester.
- **Fila de atendimento:** organização dos atendimentos conforme a prioridade.
- **Gerenciamento de atendimentos:** geração de atendimentos e atualização de seus estados.
- **Autenticação:** login com geração de tokens JWT.
- **Controle de acesso:** permissões diferenciadas para administradores e profissionais.

## Regras de negócio

O TriageFlow utiliza regras específicas para manter a organização do fluxo de atendimento:

- A prioridade da fila considera a classificação de risco.
- Os atendimentos são organizados dinamicamente, não seguindo apenas a ordem de chegada.
- Cada triagem está vinculada a um paciente.
- Um paciente pode possuir múltiplas triagens.
- O estado de um atendimento é controlado por regras de transição.
- O encaminhamento ocorre somente durante o estado `EM_ATENDIMENTO`.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Spring Security
- MySQL
- Maven
- Bean Validation
- JWT (JSON Web Token)
- Swagger / OpenAPI

## Estrutura do projeto

O projeto utiliza uma arquitetura em camadas, separando as responsabilidades da aplicação.

```text
TriageFlow/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── br/com/triageflow/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── DTO/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       └── TriageflowApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .mvn/
├── pom.xml
├── README.md
└── .gitignore
```

**Responsabilidades das camadas:**

- `config`: configurações da aplicação e segurança.
- `controller`: recebe e responde às requisições HTTP.
- `DTO`: objetos utilizados na transferência de dados.
- `model`: entidades e classificações do sistema.
- `repository`: comunicação com o banco de dados.
- `service`: implementação das regras de negócio.

## Configuração e execução

### Pré-requisitos

- JDK 21
- Maven
- MySQL
- Banco de dados `triageflow`

### 1. Clone o repositório

```bash
git clone https://github.com/GabrielMacx/TriageFlow.git
cd TriageFlow
```

### 2. Configure o banco de dados

Crie o banco de dados no MySQL:

```sql
CREATE DATABASE triageflow;
```

### 3. Configure as variáveis de ambiente

A aplicação utiliza variáveis de ambiente para proteger informações sensíveis.

Configure as seguintes variáveis:

| Variável | Descrição |
|---|---|
| `DB_PASSWORD` | Senha do banco de dados MySQL |
| `JWT_SECRET` | Chave secreta utilizada na assinatura dos tokens JWT |

No IntelliJ IDEA, essas variáveis podem ser configuradas em:

**Run > Edit Configurations > Environment variables**

Não compartilhe ou publique os valores dessas variáveis no repositório.

### 4. Execute a aplicação

```bash
mvn spring-boot:run
```

Após a inicialização, a API estará disponível em:

```text
http://localhost:8080
```

## Documentação da API

O projeto utiliza Swagger/OpenAPI para documentar e testar os endpoints.

Com a aplicação em execução, acesse:

[Swagger UI](http://localhost:8080/swagger-ui/index.html)

### Principais endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/usuarios/cadastro` | Cadastro de usuário |
| POST | `/usuarios/login` | Autenticação e geração de JWT |
| GET | `/pacientes` | Listagem de pacientes |
| GET | `/pacientes/{id}` | Consulta de paciente |
| POST | `/pacientes` | Cadastro de paciente |
| DELETE | `/pacientes/{id}` | Exclusão de paciente |
| POST | `/triagens/{pacienteId}` | Registro de triagem |
| GET | `/triagens` | Consulta de triagens |
| POST | `/atendimentos/gerar/{triagemId}` | Geração de atendimento |
| GET | `/atendimentos/fila` | Consulta da fila |
| PUT | `/atendimentos/{id}/status` | Atualização do estado do atendimento |

## Segurança e autenticação

A aplicação utiliza Spring Security e JWT para proteger os endpoints.

O sistema possui dois perfis de acesso:

- **ADMIN:** administrador do sistema.
- **PROFISSIONAL:** usuário responsável pelas operações de atendimento.

O login é realizado pelo endpoint `/usuarios/login`, que retorna um token JWT. Esse token deve ser utilizado para acessar os endpoints protegidos, por meio da funcionalidade **Authorize** do Swagger.

## Equipe de desenvolvimento

Projeto desenvolvido por uma equipe de quatro integrantes do IFRN, como parte do Projeto Integrador do curso Técnico em Informática.

## Observação

O TriageFlow é um projeto acadêmico e educacional. Sua implementação tem finalidade demonstrativa e não substitui protocolos clínicos oficiais, sistemas hospitalares reais ou a avaliação de profissionais de saúde.

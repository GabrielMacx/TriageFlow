# TriageFlow

**API REST para gerenciamento de triagem e filas de atendimento hospitalar.**

A **TriageFlow** é um projeto acadêmico desenvolvido no Projeto Integrador do IFRN. O sistema busca organizar o fluxo de atendimento por meio do registro de pacientes, classificação de risco, gerenciamento da fila e acompanhamento dos atendimentos.

Inspirado no conceito de classificação de risco de Manchester, o projeto utiliza classificações registradas por um profissional em um ambiente de simulação. Não se destina ao uso clínico real.

**Tecnologias**

Java
Spring Boot
Spring Web
Spring Data JPA
MySQL
Bean Validation
Swagger/OpenAPI

**Funcionalidades**

Cadastro e gerenciamento de pacientes.
Registro e consulta de triagens.
Classificação de risco.
Organização da fila por prioridade.
Gerenciamento do estado dos atendimentos.

Funcionalidades previstas; a disponibilidade de cada recurso depende do estado atual da implementação.

**Arquitetura**

O projeto utiliza uma arquitetura em camadas para separar as responsabilidades da aplicação:

controller: endpoints REST.
service: regras de negócio.
repository: acesso aos dados.
model: entidades e enums.
dto: objetos de transferência de dados.
exception: tratamento de erros.

Como executar

**Pré-requisitos**

JDK compatível com o projeto (21).
Maven.
MySQL configurado para a aplicação.

**Instalação**

git clone URL_DO_REPOSITORIO
cd triageflow

Configure a conexão com o banco de dados no arquivo src/main/resources/application.properties, utilizando suas próprias credenciais locais.

Execute a aplicação:

mvn spring-boot:run

Documentação da API

Após configurar o Swagger/OpenAPI, acesse:

http://localhost:8080/swagger-ui/index.html

Testes

Os endpoints podem ser testados utilizando Postman ou a interface do Swagger. Os testes devem verificar as operações disponíveis, as validações, as respostas de erro e as regras de negócio.

**Projeto acadêmico**

Desenvolvido por uma equipe de quatro integrantes para o Projeto Integrador do IFRN.

A TriageFlow é uma aplicação educacional e não substitui protocolos clínicos oficiais nem a avaliação de profissionais de saúde.
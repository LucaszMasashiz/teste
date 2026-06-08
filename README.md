# Spring Boot Products API - Java 21

Projeto completo em Spring Boot para testes de GitHub, VSCode, build, deploy e container.

## Tecnologias

- Java 21
- Spring Boot 3.3.6
- Maven
- Spring Web
- Spring Validation
- Spring Actuator
- JUnit / MockMvc

## Estrutura principal

```text
.
├── pom.xml
├── src
│   ├── main
│   │   ├── java/br/com/edson/productsdemo
│   │   └── resources/application.properties
│   └── test/java/br/com/edson/productsdemo
├── Dockerfile
├── docker-compose.yml
├── requests/products.http
└── .vscode
```

## O que precisa instalar por fora no Linux

Você precisa ter:

- Java JDK 21
- Maven
- VSCode
- Git

Verifique assim:

```bash
java -version
mvn -v
git --version
```

## Como rodar localmente

Na pasta do projeto, onde está o `pom.xml`, execute:

```bash
mvn spring-boot:run
```

Acesse:

```text
http://localhost:8080
```

## Endpoints

### Página inicial

```http
GET /
```

### Health simples

```http
GET /health
```

### Health do Actuator

```http
GET /actuator/health
```

### Listar produtos

```http
GET /api/products
```

### Pesquisar produtos

```http
GET /api/products?search=notebook
```

### Filtrar por categoria

```http
GET /api/products?category=Eletrônicos
```

### Buscar produto por ID

```http
GET /api/products/1
```

### Criar produto

```http
POST /api/products
Content-Type: application/json

{
  "name": "Produto Novo",
  "description": "Descrição do produto novo",
  "price": 199.90,
  "stock": 15,
  "category": "Testes"
}
```

### Atualizar produto

```http
PUT /api/products/1
Content-Type: application/json

{
  "name": "Produto Atualizado",
  "description": "Descrição atualizada",
  "price": 299.90,
  "stock": 20,
  "category": "Atualizados"
}
```

### Deletar produto

```http
DELETE /api/products/1
```

## Rodar testes

```bash
mvn test
```

## Gerar o JAR

```bash
mvn clean package
```

O arquivo será gerado em:

```text
target/springboot-products-java21-1.0.0.jar
```

Para rodar o JAR:

```bash
java -jar target/springboot-products-java21-1.0.0.jar
```

## Rodar com Docker

```bash
docker compose up --build
```

Depois acesse:

```text
http://localhost:8080
```

## Subir para o GitHub

```bash
git init
git add .
git commit -m "Projeto Spring Boot Products Java 21"
git branch -M main
git remote add origin URL_DO_SEU_REPOSITORIO
git push -u origin main
```

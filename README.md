# LiterAlura - Catálogo de Livros (CLI)

 API **Gutendex** e persiste dados em PostgreSQL usando Spring Data JPA.

## Requisitos
- Java 11+
- Maven
- PostgreSQL (ou ajuste `application.properties` para usar outro banco)

## Como rodar (modo rápido - usando PostgreSQL local)
1. Crie um banco PostgreSQL (ex: `literalura`) e um usuário com permissão.
2. Crie um arquivo `.env` na raiz com as variáveis:
```
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/literalura
SPRING_DATASOURCE_USERNAME=seu_usuario
SPRING_DATASOURCE_PASSWORD=sua_senha
```
3. Execute:
```bash
mvn clean package
java -jar target/literalura-1.0.0.jar
```

## Funcionalidades (menu CLI)
1) Buscar livro pelo título (consulta Gutendex e salva no banco)
2) Listar livros registrados (apenas DB)
3) Listar autores (apenas DB)
4) Listar autores vivos em um ano específico (apenas DB)
5) Listar livros por idioma (apenas DB)
0) Sair

## Observações
- A API usada é `https://gutendex.com` (não requer chave).
- Entidades: `Author` (nome, birthYear, deathYear), `Book` (gutendexId, title, language, downloads, author).

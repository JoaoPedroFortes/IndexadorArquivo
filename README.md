# 📂 Indexador de Arquivos - Prova de Conceito

> Prova de conceito de um indexador de arquivos usando Java + Spring Boot + PostgreSQL.  
> Permite adicionar arquivos, indexar o conteúdo e realizar buscas full-text.
---

## ⚙️ Pré-requisitos

- Java 21
- Docker & Docker Compose
- PostgreSQL (via Docker Compose)

## 💡 Como funciona

- O projeto recebe arquivos enviados pelo endpoint `/api/arquivo`.
- Para arquivos PDF, o **Apache PDFBox** é utilizado para extrair o texto.
- O conteúdo extraído é indexado no PostgreSQL usando `tsvector` para permitir buscas full-text.
- A extensão `unaccent` do PostgreSQL é usada para ignorar acentos e melhorar a correspondência de termos.
- Ao consultar pelo endpoint `/api/arquivo/by-conteudo`, o sistema realiza a busca no índice full-text e retorna os metadados do arquivo correspondentes ao termo pesquisado.

---

## 🚀 Configuração

1. Subir o PostgreSQL via Docker Compose:

```bash
   docker compose -f docker-compose-postgres.yaml up -d
```

2. Rodar o Script SQL para criar tablea e índice
``` bash
   psql -h localhost -U postgres -d arquivo_db -f script.sql
```
3. Configurar application.properties
``` bash
   spring.datasource.url=jdbc:postgresql://localhost:5432/archive
   spring.datasource.username=admin
   spring.datasource.password=postgres
   spring.jpa.hibernate.ddl-auto=update
```

## 📬 Endpoints

### 1️⃣ Adicionar arquivo

**POST** `/api/arquivo`

Form-data esperado:

- `caminho` → caminho em que o arquivo será salvo
- `file` → arquivo a ser enviado

Exemplo com `curl`:

```bash
   curl -X POST http://localhost:8080/api/arquivo \
  -F "caminho=C:/indexador" \
  -F "file=@/path/para/seu/arquivo.pdf"
```

### 2️⃣ Buscar arquivo pelo conteúdo

**GET** `/api/arquivo/by-conteudo`

Parâmetro:

- `conteudo` → texto a ser buscado no arquivo (pode ser o nome do arquivo ou um texto presente no conteúdo do arquivo)

Exemplo com `curl`:

```bash
   curl "http://localhost:8080/api/arquivo/by-conteudo?conteudo=Joao"
```
Exemplo de retorno

```bash
   [
    {
        "id": 1,
        "nomeArquivo": "Joao Pedro Fortes.pdf",
        "dataInsercao": "2025-10-24",
        "caminhoArquivo": "C:\\indexador\\Joao Pedro Fortes.pdf"
    }
]
```

## ⚠️ Observações

- Este projeto é **uma prova de conceito**, não recomendado para produção.
- O campo `conteudo_tsv` no PostgreSQL é usado para busca full-text.
- A extensão `unaccent` é necessária para ignorar acentos.
- O script `script.sql` **precisa ser executado** para criar a tabela e o índice GIN.

---

## 🛠 Estrutura do projeto

- `src/main/java` → código-fonte Spring Boot (controllers, services, repository, entity)
- `docker-compose-postgres.yaml` → setup do banco
- `script.sql` → criação da tabela e índice full-text
- `README.md` → documentação da POC


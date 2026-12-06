# EntreLinhas

O **EntreLinhas** é uma aplicação backend desenvolvida em Java e Spring Boot para auxiliar na interpretação de conteúdos textuais presentes em imagens. O sistema utiliza OCR para extrair o texto e inteligência artificial para gerar análises contextualizadas.

## Tecnologias

- Java 21
- Spring Boot 4
- Maven
- MySQL
- Tesseract OCR
- OpenCV
- Ollama (Llama 3)
- JWT para autenticação

## Estrutura do projeto

```text
src/
├── main/
│   ├── java/com/entrelinhas/api/
│   │   ├── config/       # Configurações
│   │   ├── controller/   # Endpoints da API
│   │   ├── dto/          # Objetos de transferência
│   │   ├── entity/       # Entidades do banco
│   │   ├── repository/   # Acesso aos dados
│   │   ├── security/     # Autenticação e segurança
│   │   └── service/      # Regras de negócio
│   └── resources/
│       ├── prompts/      # Prompts utilizados pela IA
│       ├── resultados/   # Resultados experimentais
│       └── application.properties
└── test/                 # Testes
```

## Pré-requisitos

Antes de executar o projeto, instale e configure:

- **Java 21** ou superior compatível.
- **MySQL 8**.
- **Tesseract OCR**, com os arquivos de idioma necessários.
- **Ollama**, com o modelo Llama 3 disponível.
- Git.

## Como executar

### 1. Clonar o repositório

```bash
git clone https://github.com/entrelinhas-ifba/entrelinhas.git
cd entrelinhas
```

### 2. Criar o banco de dados

No MySQL, execute:

```sql
CREATE DATABASE entrelinhas_db;
```

### 3. Configurar as variáveis de ambiente

O projeto utiliza variáveis de ambiente para configurações sensíveis e dependências externas.

Configure:

| Variável | Descrição |
|---|---|
| `DB_URL` | URL de conexão com o MySQL |
| `DB_USERNAME` | Usuário do banco |
| `DB_PASSWORD` | Senha do banco |
| `JWT_SECRET` | Chave secreta para autenticação JWT (mínimo de 32 caracteres) |
| `TESSERACT_DATA_PATH` | Caminho da pasta `tessdata` do Tesseract |
| `OLLAMA_URL` | Endereço do serviço Ollama |
| `OLLAMA_MODEL` | Modelo utilizado pela IA (padrão: `llama3`) |

Valores padrão importantes:

- Banco: `jdbc:mysql://localhost:3306/entrelinhas_db`
- Porta da API: `8002`
- Modelo Ollama: `llama3`

**Atenção:** o endereço configurado em `OLLAMA_URL` deve corresponder ao endpoint esperado pelo cliente Ollama implementado no projeto.

### 4. Preparar o Ollama

Com o Ollama instalado, baixe o modelo:

```bash
ollama pull llama3
```

Certifique-se de que o serviço esteja em execução antes de utilizar os endpoints de análise.

### 5. Executar a aplicação

Na raiz do projeto, execute:

**Windows:**

```powershell
.\mvnw.cmd clean install
.\mvnw.cmd spring-boot:run
```

**Linux/macOS:**

```bash
./mvnw clean install
./mvnw spring-boot:run
```

Após a inicialização, a API estará disponível em:

```text
http://localhost:8002
```

## Endpoints da API

As rotas protegidas exigem autenticação por token JWT. Apenas os endpoints de cadastro e login são públicos.

### Autenticação

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/auth/register` | Cadastrar usuário |
| POST | `/auth/login` | Autenticar usuário |

### Análise de imagens

Os endpoints recebem imagens por meio de requisições `multipart/form-data`, utilizando o campo `file`.

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/analysis` | Realizar análise simples |
| POST | `/api/analysis/profunda` | Realizar análise aprofundada |

A análise simples apresenta o tema central, a intenção do autor e as principais ideias do texto.

A análise aprofundada oferece uma interpretação mais detalhada, incluindo aspectos linguísticos, tradução, contexto histórico e figuras de linguagem.

### Histórico de análises

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/historicos` | Criar registro no histórico |
| GET | `/api/historicos` | Listar históricos |
| GET | `/api/historicos?tipo=SIMPLES` | Filtrar por tipo de análise |
| GET | `/api/historicos/{id}` | Consultar um histórico |
| PUT | `/api/historicos/{id}` | Atualizar um histórico |
| DELETE | `/api/historicos/{id}` | Excluir um histórico |
| GET | `/api/historicos/estatisticas` | Consultar estatísticas |

### Exemplo de requisição

Para realizar uma análise simples:

```bash
curl -X POST http://localhost:8002/api/analysis \
  -H "Authorization: Bearer SEU_TOKEN" \
  -F "file=@imagem.png"
```

Para realizar uma análise aprofundada:

```bash
curl -X POST http://localhost:8002/api/analysis/profunda \
  -H "Authorization: Bearer SEU_TOKEN" \
  -F "file=@imagem.png"
```

## Observações

- As rotas protegidas exigem um token JWT obtido no login.
- O tamanho máximo de upload configurado é de 20 MB.
- O funcionamento das análises depende do MySQL, do Tesseract OCR e do Ollama.
- Os prompts utilizados nas interpretações estão disponíveis em `src/main/resources/prompts`.
- Os resultados e registros dos experimentos estão em `src/main/resources/resultados`.




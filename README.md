# POC Kafka

Proof of Concept de uma aplicação Spring Boot com Kafka e Avro para serialização de mensagens.

## � Fluxograma da Aplicação

A seguir, um fluxo simplificado de como a aplicação processa uma mensagem com schema do Avro e publica no Kafka:

```mermaid
flowchart LR
    A[Cliente envia POST /pessoas] --> B[Controller recebe a requisição]
    B --> C[Service cria o objeto Pessoa]
    C --> D[Schema Avro define a estrutura]
    D --> E[Producer serializa a mensagem em Avro]
    E --> F[Kafka publica no tópico pessoas]
    F --> G[Consumer/Listener lê a mensagem]
    G --> H[Deserializa com Avro]
    H --> I[Processa a informação]
```

## �📋 Requisitos

- Java 17+
- Docker e Docker Compose
- Gradle (ou usar o wrapper incluído)

## 🚀 Como Executar

### 1. Iniciar o Kafka e Dependências

Inicie os serviços usando Docker Compose:

```bash
docker-compose up -d
```

Isso iniciará:
- **Zookeeper** (porta 2181)
- **Kafka** (porta 9092)
- **Schema Registry** (porta 8081)
- **Control Center** (porta 9021) - UI para monitorar Kafka

Aguarde alguns segundos para os serviços ficarem prontos.

### 2. Compilar o Projeto

Use o Gradle para compilar o projeto (isso também gera as classes Avro):

```bash
./gradlew clean build
```

Ou no Windows:

```bash
gradlew.bat clean build
```

### 3. Executar a Aplicação

Inicie a aplicação Spring Boot:

```bash
./gradlew bootRun
```

A aplicação estará disponível em `http://localhost:8080`

## 📝 Usando a API

### Enviar uma Pessoa para o Kafka

Use o seguinte comando curl para enviar uma mensagem:

```bash
curl -X POST http://localhost:8080/pessoas \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Silva",
    "idade": 30,
    "endereco": "Rua das Flores, 123"
  }'
```

**Resposta esperada:**
```
Pessoa enviada para o Kafka com sucesso
```

## 🔍 Monitorar no Kafka

### Acessar o Control Center
- Abra [http://localhost:9021](http://localhost:9021) no navegador

### Ver mensagens do Kafka (CLI)

Entre no container do Kafka:

```bash
docker exec -it poc-kafka-kafka-1 bash
```

Liste os tópicos:

```bash
kafka-topics --bootstrap-server localhost:9092 --list
```

Consuma mensagens de um tópico:

```bash
kafka-console-consumer --bootstrap-server localhost:9092 --topic pessoas --from-beginning
```

## 📁 Estrutura do Projeto

```
src/main/
├── avro/
│   └── pessoa.avsc          # Schema Avro
├── kotlin/com/example/poc/
│   ├── PoCApplication.kt    # Classe principal
│   ├── controller/
│   │   └── PessoaController.kt
│   └── service/
│       └── PessoaProducerService.kt
└── resources/
    └── application.yml      # Configurações Spring
```

## ⚙️ Configurações

As configurações da aplicação estão em `src/main/resources/application.yml`

### Variáveis importantes:
- `spring.kafka.bootstrap-servers`: Endereço do Kafka (padrão: localhost:9092)
- `spring.kafka.schema.registry.url`: URL do Schema Registry (padrão: http://localhost:8081)

## 🛑 Parar a Aplicação

Para parar a aplicação Spring Boot:
- Pressione `Ctrl + C` no terminal

Para parar os serviços do Docker:

```bash
docker-compose down
```

Para remover também os volumes (dados):

```bash
docker-compose down -v
```

## 🐛 Troubleshooting

### Erro: "Connection refused" ao conectar com Kafka
- Certifique-se de que o Docker Compose está rodando: `docker ps`
- Aguarde alguns segundos para os serviços iniciarem

### Erro: "Failed to connect to Schema Registry"
- Verifique se o Schema Registry está rodando: `docker ps | grep schema-registry`
- Verifique a URL em `application.yml`

### Erro de compilação com Avro
- Delete a pasta `build/` e tente novamente: `./gradlew clean build`

## 📚 Referências

- [Spring Kafka Documentation](https://spring.io/projects/spring-kafka)
- [Apache Avro](https://avro.apache.org/)
- [Confluent Kafka Docker](https://hub.docker.com/r/confluentinc/cp-kafka)
# uni-class-poc-kafka

#!/bin/bash

# Criar o tópico pessoa-topic
echo "Criando tópico pessoa-topic..."
docker exec poc-luan-kafka-1 kafka-topics --create \
    --bootstrap-server kafka:29092 \
    --topic pessoa-topic \
    --partitions 1 \
    --replication-factor 1 \
    --if-not-exists

# Registrar o schema Avro no Schema Registry
echo "Registrando schema Avro..."
curl -X POST http://localhost:8081/subjects/pessoa-topic-value/versions \
    -H "Content-Type: application/vnd.schemaregistry.v1+json" \
    -d '{
      "schema": "{\"type\":\"record\",\"name\":\"Pessoa\",\"namespace\":\"com.example.avro\",\"fields\":[{\"name\":\"nome\",\"type\":\"string\"},{\"name\":\"idade\",\"type\":\"int\"},{\"name\":\"endereco\",\"type\":\"string\"}]}"
    }'

# Verificar tópicos criados
echo ""
echo "Tópicos:"
docker exec poc-luan-kafka-1 kafka-topics --list --bootstrap-server kafka:29092

# Verificar schemas registrados
echo ""
echo "Schemas:"
curl http://localhost:8081/subjects

echo ""
echo "✓ Setup concluído!"

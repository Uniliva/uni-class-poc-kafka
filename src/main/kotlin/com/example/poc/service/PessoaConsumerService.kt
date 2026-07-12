package com.example.poc.service

import com.example.avro.Pessoa
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Service

@Service
class PessoaConsumerService {

    private val log = LoggerFactory.getLogger(javaClass)

    @KafkaListener(topics = ["\${app.topic}"], groupId = "\${spring.kafka.consumer.group-id}")
    fun consumir(pessoa: Pessoa) {
        log.info("Pessoa recebida do Kafka: nome={}, idade={}, endereco={}", pessoa.getNome(), pessoa.getIdade(), pessoa.getEndereco())
    }
}

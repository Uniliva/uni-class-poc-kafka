package com.example.poc.service

import com.example.avro.Pessoa
import org.springframework.beans.factory.annotation.Value
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Service

@Service
class PessoaProducerService(
    private val kafkaTemplate: KafkaTemplate<String, Pessoa>
) {

    @Value("\${app.topic}")
    private lateinit var topic: String

    fun enviar(pessoa: Pessoa) {
        kafkaTemplate.send(topic, pessoa.getNome().toString(), pessoa)
    }
}

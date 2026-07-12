package com.example.poc.controller

import com.example.avro.Pessoa
import com.example.poc.service.PessoaProducerService
import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/pessoas")
class PessoaController(
    private val pessoaProducerService: PessoaProducerService
) {

    @PostMapping
    fun criarPessoa(@Valid @RequestBody request: PessoaRequest): ResponseEntity<String> {
        val pessoa = Pessoa.newBuilder()
            .setNome(request.nome)
            .setIdade(request.idade)
            .setEndereco(request.endereco)
            .build()

        pessoaProducerService.enviar(pessoa)
        return ResponseEntity.accepted().body("Pessoa enviada para o Kafka com sucesso")
    }
}

data class PessoaRequest(
    @field:NotBlank val nome: String,
    @field:NotNull val idade: Int,
    @field:NotBlank val endereco: String
)

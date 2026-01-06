package com.example.rabbitmq.Service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.web.client.TestRestTemplate;
import com.example.rabbitmq.Dto.TarefaDtoRequest;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TarefaIT {

    @Autowired
    private TestRestTemplate testRestTemplate;

    @Test
    @DisplayName("Deve criar uma tarefa com sucesso e retornar ela")
    public void deveCriarUmaTarefa() {

        var tarefaDtoRequest = new TarefaDtoRequest("tarefa", true);

        var request = testRestTemplate.postForEntity(
                "/tarefas/criartarefa",
                tarefaDtoRequest,
                Void.class
        );

        assertEquals(200, request.getStatusCode().value());
    }
}
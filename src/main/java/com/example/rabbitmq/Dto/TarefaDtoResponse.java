package com.example.rabbitmq.Dto;

import org.springframework.stereotype.Component;

import java.io.Serializable;

public record TarefaDtoResponse(Long id, String descricao, Boolean status) implements Serializable {
}

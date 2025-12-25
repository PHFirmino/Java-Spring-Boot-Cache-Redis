package com.example.rabbitmq.Metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Watchable;

@RequiredArgsConstructor
@Configuration
public class TarefaMetricas {

    private final MeterRegistry meterRegistry;

    @Bean
    public Counter todaTarefas() {
        return Counter.builder("tarefa.lista.todas")
                .description("Contador de todas as tarefas listadas")
                .register(meterRegistry);
    }
}

package com.example.rabbitmq.Scheduler;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class TarefaScheduler {

    @Scheduled(fixedDelay = 30, timeUnit = TimeUnit.SECONDS)
    @CacheEvict("tarefas")
    public void limparCacheTarefas(){
        System.out.println("Agendamento realizado");
    }
}

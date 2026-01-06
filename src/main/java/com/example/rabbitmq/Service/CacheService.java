package com.example.rabbitmq.Service;

import com.example.rabbitmq.Dto.TarefaDtoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class CacheService {

    private final CacheManager cacheManager;

    private final TarefaService tarefaService;

    public void evictAllCacheValues(String nomeCache){
        Objects.requireNonNull(cacheManager.getCache(nomeCache)).clear();
    }

    @CachePut("tarefas")
    public List<TarefaDtoResponse> updateCacheValues(){
        return tarefaService.listaTarefasSemCache();
    }
}

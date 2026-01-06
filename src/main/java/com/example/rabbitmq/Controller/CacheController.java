package com.example.rabbitmq.Controller;

import com.example.rabbitmq.Dto.TarefaDtoResponse;
import com.example.rabbitmq.Service.CacheService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/cache")
public class CacheController {

    private final CacheService cacheService;

    @PostMapping("/limparCache")
    public ResponseEntity<Void> limparCache(@RequestParam String nomeCache){
        cacheService.evictAllCacheValues(nomeCache);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/atualizarCache")
    public ResponseEntity<List<TarefaDtoResponse>> atualizarCache(){
        return ResponseEntity.ok(
                cacheService.updateCacheValues()
        );
    }
}

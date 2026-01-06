package com.example.rabbitmq.Service;

import com.example.rabbitmq.Dto.TarefaDtoResponse;
import com.example.rabbitmq.Entity.TarefaEntity;
import com.example.rabbitmq.Mapper.MapperTarefa;
import com.example.rabbitmq.Repository.TarefaInterfaceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.lenient;

@ExtendWith(MockitoExtension.class)
class TarefaServiceTest {

    @InjectMocks
    private TarefaService tarefaService;

    @Mock
    private TarefaInterfaceRepository tarefaInterfaceRepository;

    @Mock
    private MapperTarefa mapperTarefa;

    private TarefaDtoResponse tarefaResponseDto;

    private Long idTarefa;

    @BeforeEach
    void setUp(){
        var tarefaEntity = new TarefaEntity(1L, "Tarefa", true);
        tarefaResponseDto = new TarefaDtoResponse(1L, "Tarefa", true);
        idTarefa = 50L;

        lenient().when(tarefaInterfaceRepository.findAll()).thenReturn(List.of(tarefaEntity));
        lenient().when(mapperTarefa.paraTarefaDtoResponse(tarefaEntity)).thenReturn(tarefaResponseDto);
        lenient().when(tarefaInterfaceRepository.findById(idTarefa)).thenReturn(Optional.empty());
    }

    @Test
    @DisplayName("Deve retornar uma exceção, por não encontrar a tarefa")
    void deveRetonarUmaExcecaoAoBuscarTarefa() {
        assertThrows(NoSuchElementException.class, () -> tarefaService.buscarUmaTarefa(idTarefa));
    }

    @Test
    @DisplayName("Deve retornar um valor na lista de tarefas")
    void deveRetornarListaDeTarefa() {
        var listaTarefas = tarefaService.listaTarefas();

        assertEquals(1, listaTarefas.size());
        assertEquals(tarefaResponseDto, listaTarefas.get(0));
    }
}
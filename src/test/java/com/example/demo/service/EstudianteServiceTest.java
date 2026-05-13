package com.example.demo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.demo.model.Estudiante;
import com.example.demo.repository.EstudianteRepository;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EstudianteServiceTest {

    @Mock
    private EstudianteRepository repository;

    @InjectMocks
    private EstudianteService service;

    private Estudiante estudiante;

    @BeforeEach
    public void setup() {
        estudiante = new Estudiante();
        estudiante.setId(2L);
        estudiante.setNombre("Bencomo Alonso");
        estudiante.setEmail("bencomo.alonso@icloud.com");
        estudiante.setEdad(45);
    }

    @Test
    void testGuardarEstudiante() {
        when(repository.save(any(Estudiante.class))).thenReturn(estudiante);

        Estudiante guardado = service.guardarEstudiante(new Estudiante());

        assertNotNull(guardado);
        assertEquals("Bencomo Alonso", guardado.getNombre());
        verify(repository, times(1)).save(any(Estudiante.class));
    }

    @Test
    void testObtenerTodos() {
        when(repository.findAll()).thenReturn(List.of(estudiante));
        List<Estudiante> lista = service.obtenerTodos();
        assertFalse(lista.isEmpty());
        assertEquals(1, lista.size());
        verify(repository, times(1)).findAll();
    }
}
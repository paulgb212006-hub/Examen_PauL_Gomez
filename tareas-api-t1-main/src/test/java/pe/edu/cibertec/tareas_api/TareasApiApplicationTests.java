package pe.edu.cibertec.tareas_api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import pe.edu.cibertec.tareas_api.model.Proyecto;
import pe.edu.cibertec.tareas_api.model.Tarea;
import pe.edu.cibertec.tareas_api.repository.ProyectoRepository;
import pe.edu.cibertec.tareas_api.repository.TareaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.cibertec.tareas_api.service.TareaService;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
class TareasApiApplicationTests {

    @Mock
    private TareaRepository tareaRepository;
    @Mock
    private ProyectoRepository proyectoRepository;
    @InjectMocks
    private TareaService tareaService;
    private Tarea tarea;
    private Proyecto proyecto;

    @BeforeEach
    void setUp() {
        proyecto = new Proyecto();
        proyecto.setId(1L);
        proyecto.setNombre("Sistema de Gestión");
        proyecto.setActivo(true);

        tarea = new Tarea();
        tarea.setId(1L);
        tarea.setDescripcion("Implementar módulo de login");
        tarea.setEstado("PENDIENTE");
        tarea.setPrioridad("ALTA");
        tarea.setProyecto(proyecto);
    }


    @Test
    @DisplayName("Test 1: Listar todos las tareas")
    void testListarTodos() {
        List<Tarea> lista = Arrays.asList(tarea);
        when(tareaRepository.findAll()).thenReturn(lista);
        List<Tarea> resultado = tareaService.listarTodos();
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(tareaRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Test 2: Crear tarea correctamente")
    void testCrearExitoso() {
        when(proyectoRepository.findById(proyecto.getId())).thenReturn(Optional.of(proyecto));
        when(tareaRepository.save(any(Tarea.class))).thenReturn(tarea);
        Tarea resultado = tareaService.crear(tarea);
        assertNotNull(resultado);
        assertEquals("Implementar módulo de login", resultado.getDescripcion());
        verify(proyectoRepository, times(1)).findById(1L);
        verify(tareaRepository, times(1)).save(tarea);
    }


    @Test
    @DisplayName("Test 3: Estado inválido debe lanzar excepción")
    void testCrearEstadoInvalido() {
        Tarea tarea = new Tarea();
        tarea.setEstado("ESTADO_INVALIDO");
        tarea.setPrioridad("ALTA");
        Exception exception = assertThrows(RuntimeException.class, () -> {
            tareaService.crear(tarea);
        });

        assertEquals("Estado inválido. Debe ser: PENDIENTE, EN_PROGRESO o COMPLETADA",
                exception.getMessage());
    }






}

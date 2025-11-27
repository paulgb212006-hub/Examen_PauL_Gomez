package pe.edu.cibertec.tareas_api;



import pe.edu.cibertec.tareas_api.model.Tarea;
import pe.edu.cibertec.tareas_api.model.Usuario;
import pe.edu.cibertec.tareas_api.model.Proyecto;
import pe.edu.cibertec.tareas_api.repository.ProyectoRepository;
import pe.edu.cibertec.tareas_api.repository.UsuarioRepository;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.cibertec.tareas_api.service.ProyectoService;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProyectoServiceTest {
    @Mock
    private ProyectoRepository proyectoRepository;
    @Mock
    private UsuarioRepository usuarioRepository;
    @InjectMocks
    private ProyectoService proyectoService;
    private Proyecto proyecto;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario(1L, "Paul Gomez", "PaulGomez@example.com", "ADMIN",true);

        proyecto = new Proyecto();
        proyecto.setId(1L);
        proyecto.setNombre("Sistema de Gestión");
        proyecto.setFechaInicio(LocalDate.of(2024, 1, 10));
        proyecto.setFechaFin(LocalDate.of(2024, 2, 10));
        proyecto.setUsuario(usuario);
    }

    @Test
    @DisplayName("test 1: Retorna lista de proyectos")
    void testListarTodos() {
        List<Proyecto> lista = Arrays.asList(proyecto);
        when(proyectoRepository.findAll()).thenReturn(lista);
        List<Proyecto> resultado = proyectoService.listarTodos();
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(proyectoRepository, times(1)).findAll();
    }



    @Test
    @DisplayName("Test 2: Buscar un proyecto por ID")
    void testBuscarPorIdExitoso() {
        when(proyectoRepository.findById(1L)).thenReturn(Optional.of(proyecto));
        Optional<Proyecto> resultado = proyectoService.buscarPorId(1L);
        assertTrue(resultado.isPresent());
        assertEquals("Sistema de Gestión", resultado.get().getNombre());
        verify(proyectoRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Test 3: Crear un proyecto correctamente")
    void crear_Exitoso() {
        when(usuarioRepository.findById(usuario.getId())).thenReturn(Optional.of(usuario));
        when(proyectoRepository.save(any(Proyecto.class))).thenReturn(proyecto);
        Proyecto resultado = proyectoService.crear(proyecto);
        assertNotNull(resultado);
        assertEquals("Sistema de Gestión", resultado.getNombre());
        verify(usuarioRepository, times(1)).findById(usuario.getId());
        verify(proyectoRepository, times(1)).save(proyecto);
    }

    @Test
    @DisplayName("Test 4: Verificar que se lanza excepción cuando la fecha fin")
    void crear_FechaInvalida()  {
        Proyecto proyecto1 = new Proyecto();
        proyecto1.setFechaInicio(LocalDate.of(2024, 1, 10));
        proyecto1.setFechaFin(LocalDate.of(2024, 1, 9));
        Exception exception = assertThrows(RuntimeException.class, () -> {
            proyectoService.crear(proyecto1);
        });

        assertEquals("La fecha de fin debe ser mayor a la fecha de inicio",
                exception.getMessage());
    }











}


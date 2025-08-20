package com.example.biblioteca.service;

import com.example.biblioteca.model.Libro;
import com.example.biblioteca.repository.LibroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LibroServiceTest {

    @Mock
    private LibroRepository libroRepository;

    @InjectMocks
    private LibroService libroService;

    private Libro libro;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        libro = new Libro(1L, "El Principito", "Antoine de Saint-Exupéry", "Fábula", true);
    }

    @Test
    void testGuardarLibro() {
        when(libroRepository.save(libro)).thenReturn(libro);
        Libro resultado = libroService.guardarLibro(libro);
        assertNotNull(resultado);
        assertEquals("El Principito", resultado.getTitulo());
    }

    @Test
    void testListarLibros() {
        when(libroRepository.findAll()).thenReturn(Arrays.asList(libro));
        List<Libro> libros = libroService.listarLibros();
        assertEquals(1, libros.size());
        assertEquals("El Principito", libros.get(0).getTitulo());
    }

    @Test
    void testObtenerLibroPorId() {
        when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
        Optional<Libro> resultado = libroService.obtenerLibroPorId(1L);
        assertTrue(resultado.isPresent());
        assertEquals("El Principito", resultado.get().getTitulo());
    }

    @Test
    void testActualizarLibro() {
        when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
        when(libroRepository.save(any(Libro.class))).thenReturn(libro);

        Libro actualizado = new Libro(null, "Nuevo título", "Nuevo autor", "Nueva categoría", false);
        Libro resultado = libroService.actualizarLibro(1L, actualizado);

        assertEquals("Nuevo título", resultado.getTitulo());
        assertFalse(resultado.isDisponible());
    }

    @Test
    void testEliminarLibro() {
        doNothing().when(libroRepository).deleteById(1L);
        libroService.eliminarLibro(1L);
        verify(libroRepository, times(1)).deleteById(1L);
    }
}

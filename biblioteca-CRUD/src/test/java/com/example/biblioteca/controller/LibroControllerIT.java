package com.example.biblioteca.controller;

import com.example.biblioteca.model.Libro;
import com.example.biblioteca.repository.LibroRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class LibroControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void cleanDb() {
        libroRepository.deleteAll();
    }

    @Test
    void flujoCrudCompleto() throws Exception {
        // Crear
        Libro nuevo = new Libro(null, "Cien Años de Soledad", "Gabo", "Realismo Mágico", true);
        String json = objectMapper.writeValueAsString(nuevo);

        String location = mockMvc.perform(post("/api/libros")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.titulo").value("Cien Años de Soledad"))
                .andReturn().getResponse().getContentAsString();

        // Listar
        mockMvc.perform(get("/api/libros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titulo").value("Cien Años de Soledad"));

        // Obtener por ID (tomamos el primero)
        Long id = libroRepository.findAll().get(0).getId();
        mockMvc.perform(get("/api/libros/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.autor").value("Gabo"));

        // Actualizar
        Libro actualizado = new Libro(null, "Cien Años (Ed.)", "Gabo", "Realismo Mágico", false);
        mockMvc.perform(put("/api/libros/" + id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(actualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.disponible").value(false));

        // Eliminar
        mockMvc.perform(delete("/api/libros/" + id))
                .andExpect(status().isNoContent());
    }
}

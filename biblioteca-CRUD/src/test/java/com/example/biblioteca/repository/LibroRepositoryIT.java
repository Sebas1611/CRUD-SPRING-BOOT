package com.example.biblioteca.repository;

import com.example.biblioteca.model.Libro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class LibroRepositoryIT {

    @Autowired
    private LibroRepository libroRepository;

    @Test
    void guardarYListar() {
        Libro libro = new Libro(null, "1984", "George Orwell", "Distopía", true);
        libroRepository.save(libro);

        List<Libro> all = libroRepository.findAll();
        assertFalse(all.isEmpty());
        assertEquals("1984", all.get(0).getTitulo());
    }
}

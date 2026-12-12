package io.github.netoodiBR.libraryapi.repository;

import io.github.netoodiBR.libraryapi.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AutorRepository extends JpaRepository <Autor, UUID> {
}

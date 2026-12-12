package io.github.netoodiBR.libraryapi.repository;

import io.github.netoodiBR.libraryapi.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LivroRepository extends JpaRepository<Livro, UUID> {
}

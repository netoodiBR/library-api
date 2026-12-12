package io.github.netoodiBR.libraryapi.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Livro {

    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name="isbn",nullable = false, length = 20)
    private Boolean isbn;

    @Column(name="titulo", nullable = false, length=20)
    private String titulo;

    @Column(name="data_publicacao", nullable = false)
    private LocalDateTime data_publicacao;

    @Enumerated(EnumType.STRING)
    @Column(name="genero", nullable = false, length = 30)
    private GeneroLivro genero;

    @Column(name="preco", precision = 18, scale = 2)
    private BigDecimal preco;

    @ManyToOne //muitos livros para um autor
    @JoinColumn(name="id_autor")
    private Autor autor;




}

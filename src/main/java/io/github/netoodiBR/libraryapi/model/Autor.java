package io.github.netoodiBR.libraryapi.model;

import jakarta.persistence.*;
import lombok.Data;


import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name ="autor", schema="public")
@Data
public class Autor {

    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name ="nome", length=100, nullable = false)
    private String nome;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public LocalDate getData_nascimento() {
        return data_nascimento;
    }

    public void setData_nascimento(LocalDate data_nascimento) {
        this.data_nascimento = data_nascimento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Column(name="data_nascimento", nullable = false)
    private LocalDate data_nascimento;

    @Column(name="nacionalidade", nullable = false, length = 50)
    private String nacionalidade;


    @Deprecated
    public Autor(){

    }

    @OneToMany(mappedBy = "autor") //um autor pode ter varios livros
    private List<Livro> livros;

    public Autor(String nome, String nacionalidade, LocalDate data_nascimento) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.data_nascimento = data_nascimento;
    }
}

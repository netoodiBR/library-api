package io.github.netoodiBR.libraryapi.repository;

import io.github.netoodiBR.libraryapi.model.Autor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class AutorRepositoryTest {

    @Autowired
    AutorRepository repository;

    @Test
    public void salvarTest(){  Autor autor = new Autor();
        autor.setNome("George Orwell");
        autor.setNacionalidade("Brasileiro");
        autor.setData_nascimento(LocalDate.of(1903,6,25));

        var autorSalvo = repository.save(autor);
        System.out.println("Autor salvo: " + autorSalvo);
    }

}

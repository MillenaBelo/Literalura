package br.com.alura.literalura.model;
import br.com.alura.literalura.model.livro.DadosLivro;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GutendexResponse(@JsonAlias("results") List<DadosLivro> resultado) {
}

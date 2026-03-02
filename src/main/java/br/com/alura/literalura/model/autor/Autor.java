package br.com.alura.literalura.model.autor;
import br.com.alura.literalura.model.livro.Livro;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name="autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private Integer anoNascimento;
    private Integer anoFalecimento;
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Livro> livrosLista = new ArrayList<Livro>();

    public Autor(){}

    public Autor(DadosAutor dadosAutor){
        this.nome = dadosAutor.nome();
        this.anoFalecimento = dadosAutor.dataFalecimento();
        this.anoNascimento = dadosAutor.dataNascimento();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getAnoFalecimento() {
        return anoFalecimento;
    }

    public void setAnoFalecimento(Integer anoFalecimento) {
        this.anoFalecimento = anoFalecimento;
    }

    public Integer getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(Integer anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    public List<Livro> getLivrosLista() {
        return livrosLista;
    }

    public void setLivrosLista(List<Livro> livrosLista) {
        this.livrosLista = livrosLista;
    }

    @Override
    public String toString(){
        String nomesLivros = livrosLista.stream()
                .map(Livro::getTitulo)
                .collect(Collectors.joining(" | "));
        return "Nome: " + nome + '\n' +
                "Ano de Nascimento: " + anoNascimento + '\n' +
                "Ano de Falecimento: " + anoFalecimento + '\n' +
                "Livros: \n" + nomesLivros + '\n' +
                "_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*";
    }
}

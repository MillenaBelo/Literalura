package br.com.alura.literalura.model.livro;
import br.com.alura.literalura.model.autor.Autor;
import jakarta.persistence.*;


@Entity
@Table(name="livros")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Autor autor;
    private String titulo;
    private String idioma;
    private String numeroDownloads;
    @Column(columnDefinition = "TEXT")
    private String sinopse;

    public Livro() {}

    public Livro(DadosLivro dadosLivro){
        this.titulo = dadosLivro.titulo();
        this.numeroDownloads = String.valueOf(dadosLivro.numeroDownloads());

        if (dadosLivro.sinopse() != null && !dadosLivro.sinopse().isEmpty()) {
            this.sinopse = dadosLivro.sinopse().get(0);
        }else{
            this.sinopse = "Sinopse não disponível.";
        }

        if (dadosLivro.idioma() != null && !dadosLivro.idioma().isEmpty()){
            this.idioma = dadosLivro.idioma().get(0);
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getNumeroDownloads() {
        return numeroDownloads;
    }

    public void setNumeroDownloads(String numeroDownloads) {
        this.numeroDownloads = numeroDownloads;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        String nomeAutor = (autor != null) ? autor.getNome() : "Autor Desconhecido";

        return "Nome: " + titulo + '\n' +
                "Autor: " + nomeAutor + '\n' +
                "Idioma: " + idioma + '\n' +
                "Número de Downloads: " + numeroDownloads + '\n' +
                "Sinopse: " + sinopse + '\n' +
                        "_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_";
    }

}

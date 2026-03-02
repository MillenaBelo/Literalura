package br.com.alura.literalura.main;

import br.com.alura.literalura.model.*;
import br.com.alura.literalura.model.autor.Autor;
import br.com.alura.literalura.model.autor.DadosAutor;
import br.com.alura.literalura.model.livro.DadosLivro;
import br.com.alura.literalura.model.livro.Livro;
import br.com.alura.literalura.repository.AutorRepository;
import br.com.alura.literalura.repository.LivroRepository;
import br.com.alura.literalura.service.ConsumoApi;
import br.com.alura.literalura.service.ConverteDados;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
import java.lang.*;

@Component
public class Main {
    
    private Scanner leitura = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://gutendex.com/books/?search=";
    @Autowired
    private LivroRepository livroRepository;
    @Autowired
    private AutorRepository autorRepository;

    private List<Livro> livrosLista;
    private List<Autor> autorLista;
    private Optional<Livro> livroOptional;
    
    public void exibeMenu(){
        var opcao = -1;
        while (opcao != 0){
            var menu = """
                    
                    Escolha uma opção:
                    
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em um determinado ano
                    5 - Listar livros em determinado idioma
                    0 - Sair
                    
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();
            
            switch (opcao){
                case 1:
                    buscarLivroPorTitulo();
                    break;
                case 2:
                    listarLivros();
                    break;
                case 3:
                    listarAutores();
                    break;
                case 4:
                    listarAutoresVivos();
                    break;
                case 5:
                    listarLivrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private void buscarLivroPorTitulo(){
        System.out.println("Digite o nome do livro: ");
        var livroBuscado = leitura.nextLine();
        Optional<Livro> livroLocal = livroRepository.findByTituloContainingIgnoreCase(livroBuscado);
        if (livroLocal.isPresent()){
            System.out.println("\n Livro encontrado na Biblioteca local. \n");
            System.out.println(livroLocal.get());
        }else{
            List<DadosLivro> dadosWeb = getDadosLivro(livroBuscado);
            if (dadosWeb != null && !dadosWeb.isEmpty()) {
                DadosLivro dadosLivro = dadosWeb.get(0);
                Livro novoLivro = guardarLivro(dadosLivro);
                System.out.println("\n  Novo livro adicionado à Biblioteca local \n");
                System.out.println(novoLivro);
            } else {
                System.out.println("Livro não encontrado.");
            }
        }
    }

    private Livro guardarLivro(DadosLivro dados) {
        Livro livro = new Livro(dados);
        if (dados.autor() != null && !dados.autor().isEmpty()) {
            DadosAutor dadosAutor = dados.autor().get(0);
            Autor autor = autorRepository.findByNome(dadosAutor.nome())
                    .orElseGet(() -> autorRepository.save(new Autor(dadosAutor)));
            livro.setAutor(autor);
            autor.getLivrosLista().add(livro);
        }
        return livroRepository.save(livro);
    }


    private List<DadosLivro> getDadosLivro(String livroBuscado) {
        var json = consumo.obterDados(ENDERECO + livroBuscado.replace(" ", "%20"));
        GutendexResponse dados = conversor.obterDados(json,  GutendexResponse.class);
        if (dados != null && dados.resultado() != null) {
            System.out.println("Livros encontrados na lista:" + dados.resultado().size());
            return dados.resultado();
        }
        return new ArrayList<>();

    }

    private void listarLivros() {
        livrosLista = livroRepository.findAll();
        livrosLista.stream()
                .sorted(Comparator.comparing(Livro::getTitulo))
                .forEach(System.out::println);
    }

    private void listarAutores() {
        autorLista = autorRepository.findAll();
        autorLista.stream()
                .sorted(Comparator.comparing(Autor::getNome))
                .forEach(System.out::println);
    }

    private void listarAutoresVivos() {
        System.out.println("Digite o ano:");
        Integer anoBuscado = leitura.nextInt();
        leitura.nextLine();

        List<Autor> autorVivo = autorRepository.autoresVivos(anoBuscado);
        if (autorVivo.isEmpty()){
            System.out.println("Nenhum autor encontrado.");
            return;
        }
        autorVivo.forEach(a -> System.out.printf("Nome: %s\nAno de nascimento: %s\nAno de falecimento: %s\n" ,
                a.getNome(),
                a.getAnoNascimento(),
                a.getAnoFalecimento()));
    }

    private void listarLivrosPorIdioma() {
        System.out.println("Digite a sigla do idioma que deseja buscar:");
        var idiomaBuscado = leitura.nextLine();
        livrosLista = livroRepository.findByIdioma(String.valueOf(idiomaBuscado));
        livrosLista.stream()
                .sorted(Comparator.comparing(Livro::getTitulo))
                .forEach(System.out::println);
    }
}

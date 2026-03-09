package com.literalura.literalura.principal;

import com.literalura.literalura.models.*;
import com.literalura.literalura.repository.AuthorRepository;
import com.literalura.literalura.repository.BookRepository;
import com.literalura.literalura.service.ConsumoApi;
import com.literalura.literalura.service.ConverteDados;

import java.util.*;

public class Principal {

    public void exibirMenu(){
        var opcao = -1;
        while(opcao != 0){
            System.out.println("---MENU--- \n" +
                    "1 - buscar livro por nome\n"+
                    "2 - listar livros \n"+
                    "3 - listar autores \n"+
                    "4 - listar autores vivos em determinado ano \n"+
                    "5 - listar livros de um idioma especifico \n" +
                    "0 - sair \n")
                    ;
            try {
                opcao = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e){
                System.out.println("Digite apenas números.");
                sc.nextLine();
                continue;
            }
            switch (opcao) {
                case 1:
                    buscarLivros();
                    break;

                case 2:
                    listarLivros();
                    break;

                case 3:
                    listarAutores();
                    break;

                case 4:
                    listarAutoresVivosAno();
                    break;

                case 5:
                    listarLivrosIdioma();
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        }
    }

    Scanner sc = new Scanner(System.in);
    ConsumoApi consumoApi = new ConsumoApi();
    ConverteDados converteDados = new ConverteDados();
    private final String ENDERECO = "https://gutendex.com/books";
    private List<DadosBook> dadosBook = new ArrayList<>();

    private BookRepository repositoryBook;
    private AuthorRepository repositoryAuthor;
    private List<Book> books = new ArrayList<>();
    private List<Autor> author = new ArrayList<>();

    public Principal(BookRepository repositoryBook, AuthorRepository repositoryAuthor) {
        this.repositoryBook = repositoryBook;
        this.repositoryAuthor = repositoryAuthor;
    }



    private void listarLivrosIdioma() {
        System.out.println("Deseja buscar os livros de qual idioma? \n" +
                "pt - portugues\n" +
                "en - ingles\n" +
                "es - espanhol\n" +
                "fr - frances\n");
        try {
            var idiomaDigitado = sc.nextLine();
            LanguageType language = LanguageType.fromString(idiomaDigitado);
            List<Book> livrosPorIdioma = repositoryBook.findByLanguage(language);
            if(livrosPorIdioma.isEmpty()){
                System.out.println("Nenhum livro encontrado nesse idioma.");
            } else {
                livrosPorIdioma.forEach(System.out::println);
            }
        } catch (IllegalArgumentException e){
            System.out.println("Idioma inválido.");
        }
    }

    private void listarAutoresVivosAno() {
        System.out.println("Qual ano deseja verificar os autores? ");
        try {
            var year = sc.nextInt();
            sc.nextLine();
            List<Autor> autoresVivosAno = repositoryAuthor.findByYearAlive(year);
            if(autoresVivosAno.isEmpty()){
                System.out.println("Nenhum autor encontrado.");
            } else {
                autoresVivosAno.forEach(System.out::println);
            }
        } catch (InputMismatchException e){
            System.out.println("Digite um número válido.");
            sc.nextLine();
        }

    }

    private void listarAutores() {
        author = repositoryAuthor.findAll();
        author.stream()
                .sorted(Comparator.comparing(Autor::getName))
                .forEach(System.out::println);
    }

    private void listarLivros() {
        books = repositoryBook.findAll();
        books.stream()
                .sorted(Comparator.comparing(Book::getTitle))
                .forEach(System.out::println);
    }

    private void buscarLivros() {
        DadosBook dados = getDadosBook();
        if (dados == null) {
            return;
        }
        Optional<Book> livroExistente = repositoryBook.findByTitle(dados.title());
        if(livroExistente.isPresent()){
            System.out.println("Livro já existe no banco de dados.");
            return;
        }
        Autor autor;
        if(dados.authors() == null || dados.authors().isEmpty()){
            autor = new Autor();
            autor.setName("Autor desconhecido");
        }else{
            autor = new Autor(dados.authors().getFirst());
        }
        Optional<Autor> autorExistente = repositoryAuthor.findByName(autor.getName());
        if(autorExistente.isPresent()){
            autor = autorExistente.get();
        }else{
            repositoryAuthor.save(autor);
        }
        Book book = new Book(dados);
        book.setAuthor(autor);
        repositoryBook.save(book);
        System.out.println("Livro salvo com sucesso!");
    }

    private DadosBook getDadosBook() {
        System.out.println("Qual Livro voce deseja procurar?");
        var nomeBusca = sc.nextLine();
        var json = consumoApi.obterDados(ENDERECO + "?search=" + nomeBusca.replace(" ", "%20"));
        System.out.println("JSON"+json);
        DadosResposta resposta = converteDados.obterDados(json, DadosResposta.class);
        if (resposta == null || resposta.results() == null || resposta.results().isEmpty()) {
            System.out.println("Livro não encontrado.");
            return null;
        }
        return resposta.results().getFirst();
    }


}

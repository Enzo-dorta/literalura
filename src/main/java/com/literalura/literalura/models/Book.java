package com.literalura.literalura.models;


import jakarta.persistence.*;


@Entity
@Table(name = "book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String title;
    @ManyToOne
    private Autor author;
    @Column(name = "language")
    @Enumerated(EnumType.STRING)
    private LanguageType language;
    private int downloadCount ;

    public Book() {}

    public Book(DadosBook dadosBook) {
        this.title = dadosBook.title();

        if (!dadosBook.authors().isEmpty()) {
            this.author = new Autor(dadosBook.authors().getFirst());}
        this.language = LanguageType.fromString(dadosBook.languages().getFirst());
        this.downloadCount = dadosBook.downloadCount();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Autor getAuthor() {
        return author;
    }

    public void setAuthor(Autor author) {
        this.author = author;
    }

    public LanguageType getLanguage() {
        return language;
    }

    public void setLanguage(LanguageType language) {
        this.language = language;
    }

    public int getDownloadCount() {
        return downloadCount;
    }

    public void setDownloadCount(int downloadCount) {
        this.downloadCount= downloadCount;
    }

    @Override
    public String toString() {
        return "============Livros===========" +'\n' +
                ", Titulo='" + title + '\n' +
                ", Autor=" + author.getName() +'\n' +
                ", Idioma=" + language +'\n' +
                ", Quantidade de downloads=" + downloadCount +'\n';}
}

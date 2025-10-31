package com.crud.demo.book;


public class BookDTO {

    private Long id;
    private String nome;
    private String categoria;


    public BookModel transformaParaObjeto(){
        return new BookModel(id, nome, categoria);
    }

    public BookDTO() {
    }

    public BookDTO(Long id, String nome, String categoria) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}

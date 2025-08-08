package br.com.local.lojaapp;

public class Livros {
    private String titulo;
    private int imagLivro;

    public Livros(String titulo, int imagLivro) {
        this.titulo = titulo;
        this.imagLivro = imagLivro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getImagLivro() {
        return imagLivro;
    }

    public void setImagLivro(int imagLivro) {
        this.imagLivro = imagLivro;
    }
}

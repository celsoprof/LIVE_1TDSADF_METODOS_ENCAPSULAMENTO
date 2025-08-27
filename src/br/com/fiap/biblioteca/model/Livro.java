package br.com.fiap.biblioteca.model;

public class Livro {
    private int codigo;
    String titulo;
    String autor;
    String isbn;

    public void setCodigo(int codigo){
        if (codigo > 0){
            this.codigo = codigo;
        } else {
            System.out.println("Valor inválido!!");
        }
    }

    public int getCodigo(){
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}

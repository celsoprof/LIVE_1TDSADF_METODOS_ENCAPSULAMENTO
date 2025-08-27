package br.com.fiap.biblioteca.model;

import java.util.ArrayList;
import java.util.List;

public class Emprestimo {
    private int id;
    private Leitor leitor;
    private List<Exemplar> exemplares;

    // Método construtor
    public Emprestimo(Leitor leitor){
        this.leitor = leitor;
        this.exemplares = new ArrayList<Exemplar>();
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public Leitor getLeitor() {
        return leitor;
    }

    public void emprestarExemplar(Exemplar exemplar){
        if (exemplar.isEmprestado()){
            System.out.println("Livro indisponível!");
        } else {
            exemplar.setEmprestado(true);
            exemplares.add(exemplar);
        }
    }

    public void devolverExemplar(Exemplar exemplar){
        System.out.println("Devolvendo o exemplar " + exemplar.getLivro().getTitulo());
        exemplares.remove(exemplar);
        exemplar.setEmprestado(false);
    }

    public void mostrarEmprestimo(){
        System.out.println("Id do empréstimo: " + this.id);
        System.out.println("Nome do Leitor: " + leitor.getNome());
        for (Exemplar exemplar : exemplares) {
            System.out.println("Titulo: " + exemplar.getLivro().getTitulo());
        }
        System.out.println("____________________________");
    }
}

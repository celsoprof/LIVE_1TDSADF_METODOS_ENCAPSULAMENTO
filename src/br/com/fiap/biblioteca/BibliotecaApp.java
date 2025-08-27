package br.com.fiap.biblioteca;

import br.com.fiap.biblioteca.model.*;

import java.util.Scanner;

public class BibliotecaApp {
    public static void main(String[] args) {

        Livro livro = new Livro();
        livro.setCodigo(1);
        livro.setTitulo("Dom Casmurro");
        livro.setAutor("Machado de Assis");
        livro.setIsbn("1111111");

        Livro livro2 = new Livro();
        livro2.setCodigo(1);
        livro2.setTitulo("O Alquimista");
        livro2.setAutor("Paulo Coelho");
        livro2.setIsbn("222222222");

        Exemplar exemplar1 = new Exemplar();
        exemplar1.setEstado("Novo");
        exemplar1.setTombo(1);
        exemplar1.setEmprestado(false);
        exemplar1.setLivro(livro);

        Exemplar exemplar2 = new Exemplar();
        exemplar2.setEstado("Danificado");
        exemplar2.setTombo(2);
        exemplar2.setEmprestado(false);
        exemplar2.setLivro(livro);

        Exemplar exemplar3 = new Exemplar();
        exemplar3.setEstado("Novo");
        exemplar3.setTombo(3);
        exemplar3.setEmprestado(false);
        exemplar3.setLivro(livro2);

        exemplar1.mostrarDetalhesDoExemplar();
        exemplar2.mostrarDetalhesDoExemplar();

        Leitor leitor = new Leitor();
        leitor.setNome("Ana Maria");
        leitor.setTelefone("98765-0987");

        Leitor leitor2 = new Leitor();
        leitor2.setNome("Pedro da Silva");
        leitor2.setTelefone("98765-0987");

        System.out.println("************************");

        Emprestimo emprestimo = new Emprestimo(leitor);
        emprestimo.setId(100);
        emprestimo.emprestarExemplar(exemplar1);
        emprestimo.emprestarExemplar(exemplar2);
        emprestimo.emprestarExemplar(exemplar3);
        emprestimo.emprestarExemplar(exemplar3);
        emprestimo.mostrarEmprestimo();

        emprestimo.devolverExemplar(exemplar1);
        emprestimo.mostrarEmprestimo();


        Emprestimo emprestimo2 = new Emprestimo(leitor2);
        emprestimo2.setId(200);
        emprestimo2.emprestarExemplar(exemplar1);
        emprestimo2.mostrarEmprestimo();


//        int codigoDoLivro = livro.getCodigo();
//        System.out.println(codigoDoLivro);



        // Somente teste para explicar o get e set :)
//        Imc imc = new Imc();
//        imc.setAltura(178);
//        imc.setPeso(90);
//
//        System.out.println(imc.getImc());

    }
}

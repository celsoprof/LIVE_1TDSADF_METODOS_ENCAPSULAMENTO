package br.com.fiap.biblioteca.model;

// Classe fora de contexto da biblioteca
// Mas vou utilizar para exemplo
public class Imc {

    private int peso;
    private int altura;
    private double imc;

    public void setPeso(int peso){
        this.peso = peso;
    }

    public int getPeso(){
        return this.peso;
    }

    public void setAltura(int altura){
        this.altura = altura;
    }

    public int getAltura(){
        return this.altura;
    }

    public double getImc(){
        double alturaEmMetros = altura / 100.0;
        imc = peso / (alturaEmMetros * alturaEmMetros);
        return imc;
    }

}

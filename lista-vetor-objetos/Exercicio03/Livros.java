package Exercicio03;
public class Livros {
    
    //Atributos
    private String nome;
    private double preco;

    //Construtores

public Livros(String nome, double preco){
    this.preco = preco;
    this.nome = nome;
}

public String getNome(){
    return nome;
}    
    
public double getPreco(){
    return preco;
}
}
package Exercicio04;
public class Livro {
    
//Atributos
private String nome;
private double preco;

    
//Construtores
public Livro(String nome, double preco){
    this.preco = preco;
    this.nome = nome;
}

//Getters
public String getNome(){
    return nome;
}    
public double getPreco(){
    return preco;
}
}

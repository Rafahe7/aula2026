package Exercicio04;
public class Livros {
    
//Atributos
private String nome;
private double preco;

    
//Construtores
public Livros(String nome, double preco){
    this.preco = preco;
    this.nome = nome;
}

//Getter
public String getNome(){
    return nome;
}    

//Método
public double getPreco(){
    return preco;
}
}

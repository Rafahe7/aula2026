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

//Tirei getNome porque não seria necessário nesse exercício  
    
public double getPreco(){
    return preco;
}
}

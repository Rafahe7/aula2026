public class Livros {
    
//Atributos
private String nome;
private double preco;

//Construtores

public Livros(String nome, double preco){
    this.preco = preco;
    this.nome = nome;
}    

//Obs: Tirei o getNome nesse exercício novamente

public double getPreco(){
    return preco;
}
}

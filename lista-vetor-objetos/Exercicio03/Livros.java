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

//Tirei o getter "getNome" porque não seria necessário usá-lo na aba Main desse exercício, deixando apenas o "getPreco"
//com intenção de me acostumar a descartar algo sem uso, que poderia ocupar memória como nesse caso específico
public double getPreco(){
    return preco;
}
}

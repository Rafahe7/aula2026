package Exercicio02;
public class Alunos {

//Atributos
private String nome;
private double nota1;
private double nota2;

//Construtores
public Alunos(String nome, double nota1, double nota2){
    this.nome = nome;
    this.nota1 = nota1;
    this.nota2 = nota2;
}
    
//Início dos getters necessários em Main
public String getNome(){
    return nome;
}

//Já aqui é um método para calcular a média e não um getter
public double calcularMedia(){
    return(nota1+nota2)/2;
}
}

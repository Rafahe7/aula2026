package Exercicio06;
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
   
public String getNome(){
    return nome;
}

public double calcularMedia(){
    return(nota1+nota2)/2;
}
}

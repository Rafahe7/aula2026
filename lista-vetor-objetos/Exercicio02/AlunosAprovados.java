package Exercicio02;
public class AlunosAprovados {

//Atributos
private String nome;
private double nota1;
private double nota2;

//Construtores

public AlunosAprovados(String nome, double nota1, double nota2){
    this.nome = nome;
    this.nota1 = nota1;
    this.nota2 = nota2;
}
public String getNome(){
    return nome;
}
public double getNota1(){
    return nota1;
}
public double getNota2(){
    return nota2;
}
public double calcularMedia(){
    return(nota1+nota2)/2;
}
}

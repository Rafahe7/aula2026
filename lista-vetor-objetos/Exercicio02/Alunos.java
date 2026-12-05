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

//Como a aba de teste (Main) nesse exercício só usa o getNome, eu poderia não colocar os seguintes getters,
//mas resolvi deixar para sinalizar que entendi a lógica com esse comentário, pois não influencia o resultado nesse caso
public double getNota1(){
    return nota1;
}
public double getNota2(){
    return nota2;
}

//Já aqui é um método para calcular a média e não um getter, então teria que existir de qualquer forma pra lógica do Main funcionar
public double calcularMedia(){
    return(nota1+nota2)/2;
}
}

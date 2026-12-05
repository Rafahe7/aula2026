package ExerciciosValendoPonto;
public class Aluno {

//Atributos
private String nome;
private double nota1;
private double nota2;

//Construtores
public Aluno(String nome, double nota1, double nota2){
    this.nome = nome;
    this.nota1 = nota1;
    this.nota2 = nota2;
}
//Único getter que será necessário nesse exercício    
public String getNome(){
    return nome;
}
//"calcularMedia" é um método utilizado/chamado pelo Main nesse exercício, então é necessário para o programa funcionar
public double calcularMedia(){
    return(nota1+nota2)/2;
}
}

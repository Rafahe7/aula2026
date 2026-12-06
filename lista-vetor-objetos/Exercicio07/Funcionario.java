package Exercicio07;
public class Funcionario {

    private String nome;
    private double salario;

    public Funcionario(String nome, double salario){
    this.nome = nome;
    this.salario = salario;
}
   
public String getNome(){
    return nome;
}

public double getSalario(){
    return salario;
}

//Criamos um método para aplicar aumento sempre que necessário com limitação de 10% de acréscimo
public void aplicarAumento(double percentual){
    if(percentual < 0 || percentual >10){
        System.out.println("Percentual inválido");
        return;
    }
    this.salario += this.salario * (percentual/100.0);

}
}


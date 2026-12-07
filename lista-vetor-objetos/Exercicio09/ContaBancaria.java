package Exercicio09;
public class ContaBancaria {

private String titular;
private double valor;

public ContaBancaria(String titular, double valor){

this.titular = titular;
this.valor = valor;    
}

public String getTitular(){
    return titular;
}

public double getValor(){
    return valor;
}

public void depositarValor(double valorDeposito){
    if(this.valor < 500.00){
        this.valor += valorDeposito;
    }
}
}

package Exercicio07;
public class Exercicio07 {
    public static void main(String[] args) throws Exception {

Funcionario[] funcionario = new Funcionario[4];

funcionario[0]= new Funcionario("Carlos",1200.00);
funcionario[1]= new Funcionario("Marcos",1500.00);
funcionario[2]= new Funcionario("Rafael",2000.00);
funcionario[3]= new Funcionario("Duda",1300.00);

//Usamos o método aplicarAumento para o funcionário na posição 0, tentando aumentar 40% de seu salário base
//O que não será possível devido ao limite percentual que colocamos no método, retornando o if lá do método
funcionario[0].aplicarAumento(40);


//Percorremos um for para aplicar 10% em todos os funcionários, imprimindo conforme o enunciado
for(int i=0; i<funcionario.length; i++){
    double salarioAnterior = funcionario[i].getSalario();
    funcionario[i].aplicarAumento(10);
    System.out.printf("%s | R$ %.2f -> R$ %.2f%n", funcionario[i].getNome(), salarioAnterior, funcionario[i].getSalario());


}
}
}

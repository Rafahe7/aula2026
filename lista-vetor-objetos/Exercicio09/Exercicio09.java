package Exercicio09;
public class Exercicio09 {
    public static void main(String[] args) throws Exception {
        
    ContaBancaria[] conta = new ContaBancaria[4];
        
    conta[0] = new ContaBancaria("Duda", 400.00);
    conta[1] = new ContaBancaria("Renato", 600.00);
    conta[2] = new ContaBancaria("Gustavo", 350.00);
    conta[3] = new ContaBancaria("Rafael", 300.00);

    for(int i=0; i<conta.length; i++){
        conta[i].depositarValor(100.00);
    System.out.printf("%s | %.2f%n", conta[i].getTitular(), conta[i].getValor());
    }
}
} 

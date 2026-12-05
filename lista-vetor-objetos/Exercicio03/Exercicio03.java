package Exercicio03;
public class Exercicio03 {

public static void main(String[] args) throws Exception {

Livros[] livro = new Livros[5];


//Sei que não precisava mas dei nome aos livros, porém sabia que o desafio tratava apenas sobre os valores
livro[0]= new Livros("Vencendo os Desafios", 120.00);
livro[1]= new Livros("O Mercado do Futuro", 90.00);
livro[2]= new Livros("Manual do Junior", 62.20);
livro[3]= new Livros("T-Intermediário", 90.00);
livro[4]= new Livros("Boas Maneiras", 125.00);

//Criei as variáveis precoTotal e precoMedio para acumular os valores e dizer a média
double precoTotal = 0.0;
double precoMedio = 0.0;

//Criei um "for" para percorrer todas as posições do vetor para somar o preço total e depois encontrar a média
for(int i=0; i<livro.length;i++){
precoTotal += livro[i].getPreco();
}
precoMedio = precoTotal/livro.length;

//Imprimi para ficar igual a saída que o exercício exigia
System.out.printf("Total: R$ %.2f%n", precoTotal);
System.out.printf("Preço médio: R$ %.2f%n", precoMedio);

}
}

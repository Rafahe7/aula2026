package Exercicio03;
public class Exercicio03 {

public static void main(String[] args) throws Exception {

Livros[] livro = new Livros[5];

//Coloquei o valor de cada um dos 5 livros do vetor
livro[0]= new Livros(120.00);
livro[1]= new Livros(90.00);
livro[2]= new Livros(62.20);
livro[3]= new Livros(90.00);
livro[4]= new Livros(125.00);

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

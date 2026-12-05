package Exercicio04;
public class Exercicio04 {

public static void main(String[] args) throws Exception {

//Criei vetor de objeto de 5 posicões
Livros[] livro = new Livros[5];

//Especifiquei quais eram os 5 objetos em suas respectivas posições
livro[0]= new Livros("Vencendo os Desafios", 120.00);
livro[1]= new Livros("O Mercado do Futuro", 90.00);
livro[2]= new Livros("Manual do Junior", 90.00);
livro[3]= new Livros("T-Intermediário", 125.00);
livro[4]= new Livros("Boas Maneiras", 62.00);

//Fiz o for para percorrer cada um dos objetos até encontrar o maior valor comparando com aquele na primeira posição"[0]"
Livros maisCaro = livro[0];
for(int i=0; i<livro.length; i++){
    if(livro[i].getPreco()>maisCaro.getPreco()){
        maisCaro = livro[i];
    }
}
//Fiz o mesmo para achar o mais barato, invertendo o > por < no for e trocando a variável maisCaro por maisBarato na estrutura do for
Livros maisBarato = livro[0];
for(int i=0; i<livro.length; i++){
    if(livro[i].getPreco()<maisBarato.getPreco()){
        maisBarato = livro[i];
    }
}

//Printei o maior e menor valor conforme pedia o enunciado
System.out.printf("Mais caro: %s (R$%.2f)%n", maisCaro.getNome(),maisCaro.getPreco());
System.out.printf("Mais barato: %s (R$%.2f)%n", maisBarato.getNome(),maisBarato.getPreco());
}
}

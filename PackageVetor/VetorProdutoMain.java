package VetorProdutos;

public class VetorProdutoMain {

    static int buscarPorNome(VetorProdutoModelo[] produto, String nome){
        for(int i=0; i< produto.length; i++){
            if(produto[i].getNome().equals(nome)){
                return i;
            }
        }
        return -1;
        }

public static void main(String[] args) {

    VetorProdutoModelo[] produto = new VetorProdutoModelo[4];
    produto[0] = new VetorProdutoModelo("Caneta", 2.50, 40);
    produto[1] = new VetorProdutoModelo("Caderno", 18.90, 7);
    produto[2] = new VetorProdutoModelo("Borracha", 1.20, 15);
    produto[3] = new VetorProdutoModelo("Lápis", 1.50, 30);

    double total = 0;
    VetorProdutoModelo menor = produto[0];
    VetorProdutoModelo maiorValor = produto[0];

    for(int i=0; i< produto.length; i++){
    produto[i].exibir();
    total += produto[i].calcularValorTotal();

    if(produto[i].getQuantidade() < menor.getQuantidade()){
        menor = produto[i];
    }

    if(produto[i].calcularValorTotal() > maiorValor.calcularValorTotal()){
        maiorValor = produto[i];
    }
    }

System.out.printf("Valor total em estoque: R$ %.2f%n",total);
System.out.printf("Menor estoque: "+ menor.getNome());

int pos = buscarPorNome(produto, "Lápis");
System.out.println("Lápis na posição: "+ pos);

System.out.printf("maior valor em estoque> R$ %s: %.2f%n", maiorValor.getNome(), maiorValor.calcularValorTotal());
}
}

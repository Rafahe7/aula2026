package Exercicio05;
public class Exercicio05 {

public static void main(String[] args) throws Exception {

Livro[] livro = new Livro[5];

livro[0]= new Livro(120.00);
livro[1]= new Livro(30.00);
livro[2]= new Livro(39.90);
livro[3]= new Livro(90.00);
livro[4]= new Livro(25.00);

//Aqui, eu apenas fiz a comparação comum e criei um contador acimaDe50 com int
int acimaDe50 = 0;
for(int i=0; i<livro.length; i++){
if(livro[i].getPreco()>50.00){
acimaDe50++;
}
}
//Imprimi para ficar igual a saída que o exercício exigia
System.out.printf("Livros acima de R$ 50.00: %d", acimaDe50);
}
}

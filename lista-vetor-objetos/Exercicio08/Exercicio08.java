public class Exercicio08 {


static int contarPorAutor(Livro[] livro, String autor){

int contadorlivroDoAutor = 0;
    for(int i=0; i<livro.length; i++){
        if(livro[i].getAutor().equals(autor)){
            contadorlivroDoAutor++;
        }
    }

return contadorlivroDoAutor;
}

public static void main(String[] args) throws Exception {

Livro[] livro = new Livro[5];

//Coloquei o valor de cada um dos 5 livros do vetor
livro[0]= new Livro("Machado de Assis","Memórias Póstumas");
livro[1]= new Livro("Clarice Linspector","Dom casmurro");
livro[2]= new Livro("Machado de Assis","Quincas Borba");
livro[3]= new Livro("Machado de Assis","Perto do Coração Selvagem");
livro[4]= new Livro("Clarice Linspector","A Hora da Estrela");

String[] buscas = {"Machado de Assis", "Clarice Linspector"};
for(int i = 0; i < buscas.length; i++){
int totalLivro = contarPorAutor(livro, buscas[i]);
        System.out.printf("%s: %d livro(s)%n",buscas[i],totalLivro);
        }
    }
}


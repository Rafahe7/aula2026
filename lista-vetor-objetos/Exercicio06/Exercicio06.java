package Exercicio06;
public class Exercicio06 {


//Criei o método de buscarPorNome antes do Main, declarando 2 parâmetros(Aluno[] aluno e String nome)
//percorrendo com "for" o vetor, testanto cada aluno em sua posição para comparar com o nome que ocupará o parâmetro String nome
static int buscarPorNome(Aluno[] aluno, String nome){
    for(int i=0; i<aluno.length; i++){
        if(aluno[i].getNome().equals(nome)){
//Se o nome for encontrado, retorna o índice(posição) onde o nome foi encontrado lá pro Main
            return i;
        }
    }
//Se o nome comparado não for encontrado no vetor Aluno, retorna -1 para o if do Main, indicando que o nome não existe no vetor
return -1;
}

//Iniciamos o Main
public static void main(String[] args) throws Exception {
       
Aluno[] aluno = new Aluno[4];

aluno[0]= new Aluno("Luiz", 8.0, 9.0);
aluno[1]= new Aluno("Patrícia", 5.0, 6.0);
aluno[2]= new Aluno("Severino", 7.0, 7.5);
aluno[3]= new Aluno("Jackson", 9.0, 9.0);

//Criamos um vetor de String com os nomes que serão testados lá em cima, no método anterior, ocupando o lugar do parâmetro String nome, uma posição por vez
String[] buscas = {"Severino", "Fernanda"};

//Criamos um for para percorrer esse novo vetor "String[] buscas" na ordem certa "(Severino[0], Fernanda[1])",
//depois com uma variável "int pos" chamamos por buscarPorNome, onde "buscas[i]" se refere aos nomes que colocamos no vetor "String[] buscas" que acabamos de criar
for(int i = 0; i < buscas.length; i++){
    int pos = buscarPorNome(aluno, buscas[i]);
    if(pos != -1){

//Se achar os devidos nomes ao percorrer o vetor Aluno[], imprime uma mensagem e se não achar imprime outra, utilizando if e else
        System.out.println(aluno[pos].getNome()+" | média: "+aluno[pos].calcularMedia());
    }else{
        System.out.println(buscas[i]+": aluno não encontrado");
        }
    }
}
}

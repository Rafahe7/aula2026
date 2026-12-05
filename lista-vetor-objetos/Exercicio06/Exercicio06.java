package Exercicio06;
public class Exercicio06 {


//Criei o método de buscarPorNome antes do Main, declarando 2 parâmetros(Alunos[] aluno e String nome)
//percorrendo o "for" testanto cada aluno em sua posição para comparar com o nome que ocupará o parâmetro String nome
static int buscarPorNome(Alunos[] aluno, String nome){
    for(int i=0; i<aluno.length; i++){
        if(aluno[i].getNome().equals(nome)){
            return i;
        }
    }
//Se o nome comparado não for encontrado no vetor Alunos, retorna -1 com a mensagem referente
return -1;
}

//Iniciamos o Main
public static void main(String[] args) throws Exception {
       
Alunos[] aluno = new Alunos[4];

aluno[0]= new Alunos("Luiz", 8.0, 9.0);
aluno[1]= new Alunos("Patrícia", 5.0, 6.0);
aluno[2]= new Alunos("Severino", 7.0, 7.5);
aluno[3]= new Alunos("Jackson", 9.0, 9.0);

//Criamos um vetor de String com os nomes que ocupará o lugar de String nome, lá em cima, no método anterior
String[] buscas = {"Severino", "Fernanda"};

//Criamos um for para percorrer o vetor "String[] buscas" na ordem certa "(Severino[0], Fernanda[1])",
//depois com uma variável "int pos" chamamos buscarPorNome, onde "buscas[i]" se refere aos nomes no vetor "String[] buscas", que tentará achar os devidos nomes em buscarPorNomes
//Se achar os devidos nomes ao percorrer o vetor Alunos[], imprime uma mensagem e se não achar imprime outra, utilizando if
for(int i = 0; i < buscas.length; i++){
    int pos = buscarPorNome(aluno, buscas[i]);
    if(pos != -1){
        System.out.println(aluno[pos].getNome()+" | média: "+aluno[pos].calcularMedia());
    }else{
        System.out.println(buscas[i]+": aluno não encontrado");
        }
    }
}
}

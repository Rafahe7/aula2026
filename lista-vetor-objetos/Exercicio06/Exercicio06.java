public class Exercicio06 {

static int buscarPorNome(Aluno[] aluno, String nome){
    for(int i=0; i<aluno.length; i++){
        if(aluno[i].getNome().equals(nome)){
            return i;
        }
    }
return -1;
}
    
public static void main(String[] args) throws Exception {
       
Aluno[] aluno = new Aluno[4];

aluno[0]= new Aluno("Luiz", 8.0, 9.0);
aluno[1]= new Aluno("Patrícia", 5.0,6.0);
aluno[2]= new Aluno("Severino", 7.0,7.5);
aluno[3]= new Aluno("Jackson", 9.0,9.0);

String[] buscas = {"Severino", "Fernanda"};  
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
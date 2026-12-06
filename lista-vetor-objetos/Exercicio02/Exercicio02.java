package Exercicio02;
public class Exercicio02 {   
     public static void main(String[] args) throws Exception {
       
        Aluno[] aluno = new Aluno[4];

        aluno[0]= new Aluno("Luiz", 8.0, 9.0);
        aluno[1]= new Aluno("Patricia", 5.0, 6.0);
        aluno[2]= new Aluno("Severino", 7.0, 7.5);
        aluno[3]= new Aluno("Jackson", 9.0, 9.0);

        System.out.println("Aprovados: ");

        for(int i = 0; i < aluno.length; i++){
            if(aluno[i].calcularMedia() >=7.0){
                System.out.println(aluno[i].getNome());
            }
        }
    }
}

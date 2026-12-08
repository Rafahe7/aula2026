public class Gerente extends Funcionario {

    //Atributos
    private String setor;

    //Construtor
    public Gerente(String nome, String cpf, double salario, String setor){
    super(nome, cpf, salario);
    this.setor = setor;
    }

    //Getters
    public String getSetor(){
        return setor;
    }
}

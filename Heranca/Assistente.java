public class Assistente extends Funcionario{

    //Atributos
    private double adicional;

    //Construtor
    public Assistente(String nome, String cpf, double salario, double adicional){
    super(nome, cpf, salario);
    this.adicional = adicional; 
    }

    //Getters
    public double getAdicional(){
        return adicional;
    }
}

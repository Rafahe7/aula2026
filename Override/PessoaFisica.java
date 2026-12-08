public class PessoaFisica extends Contribuinte {

//Atributo
private String cpf;

//Construtor
public PessoaFisica(String nome, double rendimentos, String cpf){
super(nome, rendimentos);
this.cpf = cpf;
}

@Override
public double calcularImposto() {
   
    return rendimentos*0.12;
}

@Override
public String toString() {
    return super.toString()+"PessoaFisica [cpf=" + cpf + "]";
}




}

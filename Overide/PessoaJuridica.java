public class PessoaJuridica extends Contribuinte {

//Attributo
private String cnpj;

//Construtores
public PessoaJuridica(String nome, double rendimentos, String cnpj){
super(nome, rendimentos);
this.cnpj = cnpj;
}

@Override
public double calcularImposto() {

    return rendimentos*0.15;
}

@Override
public String toString() {
    return super.toString()+"PessoaJuridica [cnpj=" + cnpj + ", toString()=" + super.toString() + "]";
}


}

public class Funcionario {
    
    //Atributos
    private String nome;
    private String cpf;
    protected double salario;

    //Construtores
    public Funcionario(String nome, String cpf, double salario){

    this.nome = nome;
    this.cpf = cpf;
    this.salario = salario;
    }

    //Getters
    public String getNome(){
        return nome;
    }

    public String getCpf(){
        return cpf;
    }

    public double getSalario(){
        return salario;
    }

    //métodos
    public void exibirDados(){
        System.out.println("Nome: " + nome + " | CPF: "+ cpf);
        System.out.printf("Salario: R$ %.2f%n", salario);
    }
    }


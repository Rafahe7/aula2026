public class TesteFuncionarios {
public static void main(String[] args) {

Gerente gerente = new Gerente("Marcos", "111.222.333-44",
5000.00, "Financeiro");

Assistente assistente = new Assistente("Julia", "555.666.777-88",
2500.00, 300.00);

System.out.println("=== Gerente ===");

gerente.exibirDados();
System.out.println("Setor: " + gerente.getSetor());

System.out.println();
System.out.println("=== Assistente ===");

assistente.exibirDados();
System.out.printf("Adicional: R$ %.2f%n", assistente.getAdicional());
}
}

package ProjetoArena;

import java.util.Scanner;

public class SistemaRPG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Arena arena = new Arena();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n1 - Cadastrar | 2 - Listar | 3 - Buscar | 4 - Atacar | 5 - Relatório | 0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Digite seu nome: ");
                String nome = sc.nextLine();

                if (nome.isBlank()) {
                    System.out.println("O nome não pode estar vazio.");
                    continue;
                }

                if (arena.buscar(nome) != -1) {
                    System.out.println("Já existe um personagem com esse nome.");
                    continue;
                }

                System.out.print("Guerreiro, Arqueiro, Mago: ");
                String classe = sc.nextLine();

                if (!classe.equals("Guerreiro") && !classe.equals("Arqueiro") && !classe.equals("Mago")) {
                    System.out.println("Classe inválida.");
                    continue;
                }

                System.out.print("Nível (1 a 10): ");
                int nivel = sc.nextInt();
                sc.nextLine();

                if (nivel < 1 || nivel > 10) {
                    System.out.println("Nível deve ser entre 1 e 10.");
                    continue;
                }

                System.out.print("Atributo principal (1 a 10): ");
                int atributo = sc.nextInt();
                sc.nextLine();

                if (atributo < 1 || atributo > 10) {
                    System.out.println("Atributo deve ser entre 1 e 10.");
                    continue;
                }

                Personagem p = null;
                if (classe.equals("Guerreiro")) {
                    p = new Guerreiro(nome, nivel, atributo);
                } else if (classe.equals("Arqueiro")) {
                    p = new Arqueiro(nome, nivel, atributo);
                } else if (classe.equals("Mago")) {
                    p = new Mago(nome, nivel, atributo);
                }

                if (arena.cadastrar(p)) {
                    System.out.println("Cadastrado!");
                } else {
                    System.out.println("Arena cheia!");
                }

            } else if (opcao == 2) {
                arena.listar();

            } else if (opcao == 3) {
                System.out.print("Nome para buscar: ");
                String nome = sc.nextLine();

                if (nome.isBlank()) {
                    System.out.println("Digite um nome para buscar.");
                    continue;
                }

                int pos = arena.buscar(nome);
                if (pos == -1) {
                    System.out.println("Não encontrado.");
                } else {
                    System.out.println("Encontrado no lugar " + (pos + 1) + ".");
                }

            } else if (opcao == 4) {
                System.out.print("Atacante: ");
                String a = sc.nextLine();
                System.out.print("Alvo: ");
                String b = sc.nextLine();

                if (a.isBlank() || b.isBlank()) {
                    System.out.println("Atacante e alvo não podem ficar em branco.");
                    continue;
                }

                arena.atacar(a, b);

            } else if (opcao == 5) {
                arena.relatorio();

            } else if (opcao == 0) {
                System.out.println("Saindo...");
            } else {
                System.out.println("Opção inválida.");
            }
        }

        sc.close();
    }
}

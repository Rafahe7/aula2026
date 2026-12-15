package ProjetoArena;

public class Arena {
    private Personagem[] lugares = new Personagem[10];
    private int totalDano = 0;
    private int derrotadosGuerreiro = 0;
    private int derrotadosArqueiro = 0;
    private int derrotadosMago = 0;

    public int buscar(String nome) {
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null && lugares[i].getNome().equals(nome)) {
                return i;
            }
        }
        return -1;
    }

    public boolean cadastrar(Personagem p) {
        if (p == null || buscar(p.getNome()) != -1) {
            return false;
        }
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] == null) {
                lugares[i] = p;
                return true;
            }
        }
        return false;
    }

    public void listar() {
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null) {
                Personagem p = lugares[i];
                System.out.println("Lugar " + (i + 1) + ": " + p.getNome()
                        + " | Vida: " + p.getVida() + "/" + p.getVidaInicial()
                        + " | Defesa: " + p.getDefesa());
            }
        }
    }

    public void atacar(String nomeAtacante, String nomeAlvo) {
        int ia = buscar(nomeAtacante);
        int ib = buscar(nomeAlvo);
        if (ia == -1 || ib == -1) {
            System.out.println("Personagem não encontrado.");
            return;
        }
        if (ia == ib) {
            System.out.println("Não é possível atacar a si mesmo.");
            return;
        }

        Personagem atacante = lugares[ia];
        Personagem alvo = lugares[ib];

        int danoFinal = atacante.calcularDano() - alvo.getDefesa();
        if (danoFinal < 1) {
            danoFinal = 1;
        }

        int vidaAntes = alvo.getVida();
        alvo.receberDano(danoFinal);
        int danoReal = vidaAntes - alvo.getVida();
        totalDano += danoReal;

        System.out.println(atacante.getNome() + " causou " + danoReal + " de dano em " + alvo.getNome() + ".");

        if (alvo.getVida() <= 0) {
            if (alvo instanceof Guerreiro) {
                derrotadosGuerreiro++;
            } else if (alvo instanceof Arqueiro) {
                derrotadosArqueiro++;
            } else if (alvo instanceof Mago) {
                derrotadosMago++;
            }

            lugares[ib] = null;
            System.out.println(alvo.getNome() + " foi derrotado e saiu da arena.");
        }
    }

    public void relatorio() {
        int ativos = 0;
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null) {
                ativos++;
            }
        }
        System.out.println("========= RELATÓRIO =========");
        System.out.println("Dano total da batalha: " + totalDano);
        System.out.println("Ativos na arena: " + ativos);
        System.out.println("Guerreiros Derrotados: " + derrotadosGuerreiro
                + " || Arqueiros Derrotados: " + derrotadosArqueiro
                + " || Magos Derrotados: " + derrotadosMago);
    }
}

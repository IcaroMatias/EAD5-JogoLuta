import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Arrays
        Lutador[] lutadores = new Lutador[2];

        for (int i = 0; i < 2; i++) {
            System.out.println("=== Cadastro do " + (i == 0 ? "Jogador" : "Oponente") + " ===");
            System.out.print("Digite o nome do lutador: ");
            String nome = sc.next();

            System.out.println("Escolha o tipo de lutador:");
            System.out.println("1 - Leve");
            System.out.println("2 - Médio");
            System.out.println("3 - Pesado");
            int tipo = sc.nextInt();

            Lutador lutador;

            switch (tipo) {
                case 1:
                    lutador = new LutadorLeve(nome);
                    break;

                case 2:
                    lutador = new LutadorMédio(nome);
                    break;

                case 3:
                    lutador = new LutadorPesado(nome);
                    break;

                default:
                    System.out.println("Tipo inválido! Criando lutador leve por padrão.");
                    lutador = new LutadorLeve(nome);
                    break;
            }

            lutadores[i] = lutador;

        }
        System.out.println("\n--- INICIANDO O COMBATE ---");
        Lutador p1 = lutadores[0];
        Lutador p2 = lutadores[1];

        p1.atacar(p2);
        p2.defender(p1);
        p2.atacar(p2);
        p1.especial(p2);
        p2.mostrarStatus(p2);
        p1.mostrarStatus(p1);
        p1.estaVivo(p2);

    }
}
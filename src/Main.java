import formas.Exercicio1;
import pagamentos.Exercicio2;
import notificacoes.Exercicio3;
import funcionarios.Exercicio4;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n========== LAB08 - Polimorfismo ==========");
            System.out.println("1. Formas Geométricas");
            System.out.println("2. Sistema de Pagamento");
            System.out.println("3. Sistema de Notificações");
            System.out.println("4. Sistema de Funcionários");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> Exercicio1.executar();
                case 2 -> Exercicio2.executar();
                case 3 -> Exercicio3.executar();
                case 4 -> Exercicio4.executar();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}

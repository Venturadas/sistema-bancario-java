import java.util.ArrayList;
import java.util.Scanner;

/**
 * Sistema bancário simples em Java (console).
 * Permite depositar, sacar, ver saldo e consultar o histórico.
 */
public class Main {

    private static double saldo = 0; // só a classe Main tem acesso direto ao saldo
    private static final ArrayList<Double> historicoDepositos = new ArrayList<>();
    private static final ArrayList<Double> historicoSaques = new ArrayList<>();

    public static void depositar(double valor) {
        if (valor <= 0.50) {
            System.out.println("APENAS VALORES ACIMA DE R$ 0,50");
        } else {
            saldo += valor;
            historicoDepositos.add(valor);
            System.out.println("Valor de R$ " + valor + " adicionado.");
        }
    }

    public static void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("VALOR INVALIDO");
        } else if (valor > saldo) {
            System.out.println("VALOR MAIOR QUE O SALDO");
        } else {
            saldo -= valor;
            historicoSaques.add(valor);
            System.out.println("Valor de R$ " + valor + " retirado.");
        }
    }

    public static void exibirMenu() {
        System.out.println();
        System.out.println("            ==== MENU ====");
        System.out.println(" ===== 1 - VER MEU SALDO ===========");
        System.out.println(" ===== 2 - ADICIONAR SALDO =========");
        System.out.println(" ===== 3 - HISTORICO DE DEPOSITOS ==");
        System.out.println(" ===== 4 - REMOVER SALDO ===========");
        System.out.println(" ===== 5 - HISTORICO DE SAQUES =====");
        System.out.println(" ===== PARA SAIR DIGITE: SAIR ======");
        System.out.print(" ESCOLHA: ");
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String escolha = "";

        while (!escolha.equals("SAIR")) {
            exibirMenu();
            escolha = teclado.next().toUpperCase();

            if (escolha.equals("1")) {
                System.out.println("SEU SALDO É: R$ " + saldo);
            } else if (escolha.equals("2")) {
                System.out.print("VALOR PARA DEPOSITO: ");
                depositar(teclado.nextDouble());
            } else if (escolha.equals("3")) {
                for (double deposito : historicoDepositos) {
                    System.out.println("depositou: " + deposito);
                }
            } else if (escolha.equals("4")) {
                System.out.print("VALOR PARA SAQUE: ");
                sacar(teclado.nextDouble());
            } else if (escolha.equals("5")) {
                for (double saque : historicoSaques) {
                    System.out.println("sacou: " + saque);
                }
            } else if (escolha.equals("SAIR")) {
                System.out.println("Encerrando...");
            } else {
                System.out.println("OPÇÃO INVALIDA, TENTE NOVAMENTE");
            }
        }

        teclado.close();
    }
}

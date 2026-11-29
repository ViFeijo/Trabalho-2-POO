package com.trabalho.t2.app;

import java.util.Scanner;

import com.trabalho.t2.dados.Sistema;

public class App {
    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        Scanner in = new Scanner(System.in);

        while (true) {
            System.out.println("12. Salvar dados");
            System.out.println("13. Carregar dados");
            System.out.println("14. Finalizar sistema");
            System.out.println("Opção:");

            String linha = in.nextLine().trim();
            int op;
            try {
                op = Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida.");
                continue;
            }

            switch (op) {
                case 12:
                    System.out.println(sistema.salvarDados(pedirNome(in)));
                    break;
                case 13:
                    System.out.println(sistema.carregarDados(pedirNome(in)));
                    break;
                case 14:
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private static String pedirNome(Scanner in) {
        System.out.println("Nome do arquivo (sem extensão):");
        return in.nextLine().trim();
    }
}

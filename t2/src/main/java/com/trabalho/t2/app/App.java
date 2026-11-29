package com.trabalho.t2.app;

import java.util.Scanner;

import com.trabalho.t2.dados.Sistema;

public class App {
    public static void main(String[] args) {
        run(new Sistema(), new Scanner(System.in));
    }

    static void run(Sistema sistema, Scanner in) {
        while (true) {
            System.out.print("""
                    12. Salvar dados
                    13. Carregar dados
                    14. Finalizar sistema
                    Opção:
                    """);
            int op;
            try {
                op = Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida.");
                continue;
            }
            switch (op) {
                case 12 -> System.out.println(sistema.salvarDados(nome(in)));
                case 13 -> System.out.println(sistema.carregarDados(nome(in)));
                case 14 -> {
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static String nome(Scanner in) {
        System.out.print("Nome do arquivo (sem extensão):\n");
        return in.nextLine().trim();
    }
}

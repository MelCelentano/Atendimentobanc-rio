package com.mycompany.atendimentobancario;

import java.util.Scanner;

public class Atendimentobancario {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            double saldo = 1000.0; // saldo inicial fictício
            int opcao;
            
            do {
                System.out.println("\n=== Menu de Atendimento Bancário ===");
                System.out.println("1 - Consultar saldo");
                System.out.println("2 - Sacar dinheiro");
                System.out.println("3 - Depositar dinheiro");
                System.out.println("4 - Encerrar atendimento");
                System.out.print("Escolha uma opção: ");
                opcao = sc.nextInt();
                
                switch (opcao) {
                    case 1 -> System.out.printf("Seu saldo atual é: R$ %.2f%n", saldo);
                    case 2 -> {
                        System.out.print("Digite o valor do saque: R$ ");
                        double saque = sc.nextDouble();
                        if (saque > saldo) {
                            System.out.println("Erro: Saldo insuficiente!");
                        } else {
                            saldo -= saque;
                            System.out.printf("Saque realizado. Novo saldo: R$ %.2f%n", saldo);
                        }
                    }
                    case 3 -> {
                        System.out.print("Digite o valor do depósito: R$ ");
                        double deposito = sc.nextDouble();
                        saldo += deposito;
                        System.out.printf("Depósito realizado. Novo saldo: R$ %.2f%n", saldo);
                    }
                    case 4 -> System.out.println("Atendimento encerrado. Obrigado!");
                    default -> System.out.println("Opção inválida! Tente novamente.");
                }
            } while (opcao != 4);
        } // saldo inicial fictício
    }
}
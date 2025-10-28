package org.imc;


import org.imc.service.Pessoa;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static void printMenu() {
        System.out.println();
        System.out.println("1) Calcular IMC");
        System.out.println("2) Fechar Interface");
        System.out.print("Digite a sua opção: ");
        System.out.println();
    }

    public static void interpreter(Double imc) {
        if (imc == null || imc <= 0) {
            System.out.println("Valor de IMC inválido. Por favor, forneça um número positivo.");
            return;
        }

        if (imc < 18.5) {
            System.out.println("Classificação: Abaixo do peso");
        } else if (imc >= 18.5 && imc < 25) {
            System.out.println("Classificação: Peso normal");
        } else if (imc >= 25 && imc < 30) {
            System.out.println("Classificação: Sobrepeso");
        } else if (imc >= 30 && imc < 35) {
            System.out.println("Classificação: Obesidade Grau I");
        } else if (imc >= 35 && imc < 40) {
            System.out.println("Classificação: Obesidade Grau II (severa)");
        } else { // imc >= 40
            System.out.println("Classificação: Obesidade Grau III (mórbida)");
        }
    }
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        while (true) {
            printMenu();
            Integer opt = sc.nextInt();

            if (opt.equals(2)) {
                System.out.println("Saindo....");
                break;
            }

            switch (opt) {
                case 1:
                    try {
                        sc.nextLine();
                        System.out.println("Digite seu Nome: ");
                        String Nome = sc.nextLine();
                        System.out.println("Digite seu Peso: ");
                        Double Peso = sc.nextDouble();
                        System.out.println("Digite sua Altura: ");
                        Double Altura = sc.nextDouble();

                        Pessoa pessoa = new Pessoa(Nome, Peso, Altura);
                        Double imc = pessoa.calcularImc();

                        interpreter(imc);

                    } catch (RuntimeException e) {
                        throw  new RuntimeException(e);
                    }

                    break;
                default:
                    System.out.println("Opção inválida, por favor, escolha uma das opções do menu!");
            }

        }

    }
}

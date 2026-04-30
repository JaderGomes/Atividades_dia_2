package atividades_dia_2.calculator;

import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== CALCULADORA MENU ===");
            System.out.println("1 - Adicão");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o primeiro numero: ");
                    int x1 = scanner.nextInt();
                    System.out.print("Digite o segundo numero: ");
                    int y1 = scanner.nextInt();
                    System.out.println("Resultado: " + add(x1, y1));
                    break;

                case 2:
                    System.out.print("Digite o primeiro numero: ");
                    int x2 = scanner.nextInt();
                    System.out.print("Digite o segundo numero: ");
                    int y2 = scanner.nextInt();
                    System.out.println("Resultado: " + subtract(x2, y2));
                    break;

                case 3:
                    System.out.print("Quantos numeros voce quer multiplicar? ");
                    int qtdNumeros = scanner.nextInt();
                    int[] numeros = new int[qtdNumeros];

                    for (int i = 0; i < qtdNumeros; i++) {
                        System.out.print("Digite o numero " + (i + 1) + ": ");
                        numeros[i] = scanner.nextInt();
                    }

                    System.out.println("Resultado: " + multiply(numeros));
                    break;

                case 4:
                    System.out.print("Digite o numerador: ");
                    int x4 = scanner.nextInt();
                    System.out.print("Digite o denominador: ");
                    int y4 = scanner.nextInt();
                    System.out.println("Resultado: " + divide(x4, y4));
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static int add(int x, int y) {
        return x + y;
    }

    private static int subtract(int x, int y) {
        if (x > y) {
            return x - y;
        } else {
            return y - x;
        }
    }

    private static int multiply(int[] numbers) {
        int temp = 1;
        for (int num : numbers) {
            temp *= num;
        }
        return temp;
    }

    private static int divide(int x, int y) {
        if (y == 0) {
            System.out.println("Divisão por zero não permitida !");
            return 0;
        }
        return x / y;
    }
}
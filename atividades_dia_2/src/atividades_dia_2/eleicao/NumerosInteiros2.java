package atividades_dia_2.eleicao;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class NumerosInteiros2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int saoPares = 0;
        ArrayList<Integer> numerosPares = new ArrayList<>();

        System.out.println();
        System.out.print("Quantos números você deseja digitar: ");
        int quantidadeDeNumeros = input.nextInt();

        int[] numeros = new int[quantidadeDeNumeros];

        for (int i = 0; i < numeros.length; i++) {
            System.out.printf("Entre com a posição %d: ", i + 1);
            numeros[i] = input.nextInt();
            saoPares += (numeros[i] % 2 == 0) ? 1 : 0;
            numerosPares.add((numeros[i] % 2 == 0) ? numeros[i] : null);
        }

        numerosPares.removeIf(n -> n == null);

        System.out.println();

        System.out.println(
            (numeros.length == 1)
                ? "O número digitados é: " + Arrays.toString(numeros) + " "
                : "Os números digitados são: " + Arrays.toString(numeros) + " "
        );

        System.out.println(
            (saoPares == 1)
                ? "A quantidade de numeros pares é " + saoPares + "."
                : "Desses números apenas " + saoPares + " são pares."
        );

        System.out.println(
            (saoPares == 1)
                ? numerosPares + " é um numero par"
                : "Os numeros pares são: " + numerosPares
        );

        input.close();
    }
}
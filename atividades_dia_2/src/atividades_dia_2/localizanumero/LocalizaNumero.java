package atividades_dia_2.localizanumero;

import java.util.Scanner;

//Fa�a um programa para pesquisar o valor 8 no vetor dado:
//inteiro vetor[] = {1, 3, 5, 8, 9, 10}
public class LocalizaNumero {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        int vetor[] = new int[6];

        // recebendo valores do usuário
        System.out.println("O vetor deve ter 6 numeros");
        for (int j = 0; j < 6; j++) {
            System.out.print("Digite o valor da posição " + j + ": ");
            vetor[j] = scanner.nextInt();
        }
		int numero = 8;
		boolean achou = false;
		int i;
		for ( i=0; i<vetor.length; i++) {
			if (vetor[i] == numero){
				achou = true;
				break;
		    }
		}
		if (achou) {
	        System.out.println("Achei");
	        System.out.printf("Na Posição %d está localizado do numero %d.", i, vetor[i]);			
		}
	}

}
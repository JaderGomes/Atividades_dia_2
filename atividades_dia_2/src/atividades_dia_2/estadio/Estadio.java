package atividades_dia_2.estadio;

import java.util.Scanner;

public class Estadio {
	public static void main(String[] args) {
		Scanner scanner = new Scanner (System.in);
		
		double precoA = 50.0;
		double precoB = 30.0;
		double precoC = 20.0;
		
		System.out.println("Quantidades de ingressos vendidos da classe A");
		int quantidadeA = scanner.nextInt();
		
		System.out.println("Quantidades de ingressos vendidos da classe B");
		int quantidadeB = scanner.nextInt();
		
		System.out.println("Quantidades de ingressos vendidos da classe C");
		int quantidadeC = scanner.nextInt();
		
		double total = (precoA * quantidadeA) + (precoB * quantidadeB) + (precoC * quantidadeC);
		System.out.println("O valor total das vendas de ingressos foi: " + total); 
		scanner.close();
	}
}

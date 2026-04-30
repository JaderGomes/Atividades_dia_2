package atividade_dia_2.objetos;

public class Carro {
	String cor;
	boolean ligado;

	public Carro(String cor) {
		this.cor = cor;
		this.ligado = false;
	}

	public void ligar() {
		ligado = true;
		System.out.println("O carro foi ligado.");
	}

	public void desligar() {
		ligado = false;
		System.out.println("O carro foi desligado.");
	}

	public void andar() {
		if (ligado) {
			System.out.println("O carro está andando.");
		} else {
			System.out.println("O carro não pode andar, está desligado.");
		}
	}
}
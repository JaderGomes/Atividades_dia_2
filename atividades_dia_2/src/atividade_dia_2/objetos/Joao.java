package atividade_dia_2.objetos;

public class Joao {
	String cpf;
	Casa casa;
	Carro carro;
	Arvore arvore;

	public Joao(String cpf, Casa casa, Carro carro, Arvore arvore) {
		this.cpf = cpf;
		this.casa = casa;
		this.carro = carro;
		this.arvore = arvore;
	}

	public void pegarFruto() {
		if (arvore.temFruto) {
			System.out.println("João subiu na árvore e pegou " + arvore.fruto);
		} else {
			System.out.println("A árvore não tem frutos, João não subiu.");
		}
	}

	public void irParaCasa() {
		System.out.println("João foi para casa.");

		if (casa.temAlmoco) {
			System.out.println("João foi almoçar.");
		} else {
			System.out.println("Não tem almoço. João foi assistir TV.");
		}
	}
}
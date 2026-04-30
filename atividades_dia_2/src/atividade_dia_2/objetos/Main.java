package atividade_dia_2.objetos;

public class Main {

	public static void main(String[] args) {

		Casa casa = new Casa(123, "Rua A", false);
		Carro carro = new Carro("Vermelho");
		Arvore arvore = new Arvore("Maçã", true);

		Joao joao = new Joao("123.456.789-00", casa, carro, arvore);

		
		joao.pegarFruto();
		
		carro.andar();
		carro.ligar();
		carro.andar(); // 

		joao.irParaCasa();
	}
}
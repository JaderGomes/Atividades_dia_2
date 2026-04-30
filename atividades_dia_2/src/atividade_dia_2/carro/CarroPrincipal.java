package atividade_dia_2.carro;

public class CarroPrincipal {

	public static void main(String[] args) {
		Carro carro = new Carro ("hyundai", "vermelho", 10000.0);
		carro.buzinar();
		carro.movimentar();
		carro.ligar();
		carro.movimentar();
		carro.buzinar();

	}

}

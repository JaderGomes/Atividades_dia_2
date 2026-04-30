package atividade_dia_2.carro;


public class Carro {
	
	private String marca;
	private String codigoCor;
	private double preco;
	
	private boolean ligado;
	private boolean emMovimento;

	
	public Carro (String marca, String codigoCor, double preco) {
		this.marca = marca;
		this.codigoCor = codigoCor;
		this.preco = preco;
		this.ligado = false;
		this.emMovimento = false;
	}
	
	public void exibir() {
		System.out.println("Marca" + marca);
		System.out.println("CodigoCor" + codigoCor);
		System.out.println("Preco" + preco);		
	}
	
	public void ligar() {
		ligado = true;
		System.out.println("carro ligado");
	}
	
	public void buzinar() {
		if(emMovimento) {
			System.out.println("emitir som");
		} else {
			System.out.println("O carro precisa estar em movimento para buzinar.");
		}
	}
	
	public void movimentar() {
		if(ligado) {
			emMovimento = true;
			System.out.println("Carro em movimento");
		}else {
			System.out.println("Nao eh possivel movimentar. O carro estar desligado");
		}
	}
}

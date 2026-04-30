package atividades_dia_2.animais;

public class Dog {
	private String nome;
	private int idade;
	
	public Dog (String nome) {
		this.nome = nome;
	}
	
	public Dog (String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
	}
	
	public String emitirSom () {
		return "auau";
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getIdade() {
		return idade;
	}
	public void setIdade(int idade) {
		this.idade = idade;
	}
	
}

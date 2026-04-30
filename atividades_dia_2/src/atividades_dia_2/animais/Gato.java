package atividades_dia_2.animais;

public class Gato {
	private String nome;
	private int idade;
	
	public Gato (String nome) {
		this.nome = nome;
	}
	
	public Gato (String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
	}
	
	public String emitirSom () {
		return "miau";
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

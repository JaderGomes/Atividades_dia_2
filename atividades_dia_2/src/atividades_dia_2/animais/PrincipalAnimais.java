package atividades_dia_2.animais;

public class PrincipalAnimais {

	public static void main(String[] args) {
		Dog cachorro = new Dog ("Ralf");
		Gato bichano = new Gato ("Suzi");
		
		System.out.println(cachorro.emitirSom());
		System.out.println(bichano.emitirSom());
	}

}

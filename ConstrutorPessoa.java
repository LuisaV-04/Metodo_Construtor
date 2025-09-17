package Metodo_Construtor;

public class ConstrutorPessoa {

	public static void main(String[] args) {

		Pessoa jogador1 = new Pessoa();
		Pessoa jogador2 = new Pessoa("Messi", 38);
		Pessoa jogador3 = new Pessoa("Cristiano", 40);
		Pessoa jogador4 =new Pessoa("Gavi", 21);

		System.out.println(jogador2.getNome());
		System.out.println(jogador2.getIdade());

		System.out.println(jogador3.getNome());
		System.out.println(jogador3.getIdade());

		System.out.println(jogador4.getNome());
		System.out.println(jogador4.getIdade());	

	}

}
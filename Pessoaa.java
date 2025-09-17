package Metodo_Construtor;

public class Pessoaa {
	private String nome;
	private int idade;
	
	public Pessoaa() {
		nome = "Não informado";
		idade = 0;
	}
	
	public Pessoaa(String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
		
	}
}
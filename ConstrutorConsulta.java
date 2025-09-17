package Metodo_Construtor;

public class ConstrutorConsulta {

	public static void main(String[] args) {
		
		Consulta consulta1 = new Consulta("18/10", "Roberta", "Jéssica");
		Consulta consulta2 = new Consulta("19/10", "Robson", "Claudia");
		
		System.out.println(consulta1.getData());
		System.out.println(consulta1.getNomePaciente());
		System.out.println(consulta1.getNomeDentista());

		System.out.println(consulta2.getData());
		System.out.println(consulta2.getNomePaciente());
		System.out.println(consulta2.getNomeDentista());

	}

}
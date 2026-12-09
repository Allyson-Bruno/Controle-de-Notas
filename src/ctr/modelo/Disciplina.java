package ctr.modelo;

public class Disciplina {

	private String nome;
	private double[] notas;
	
	public Disciplina() {
		
		/*
		 * nota[0] = Disciplina1.
		 * nota[1] = Disciplina2.
		 * nota[2] = Trabalho.
		 * 
		 */
		
		notas = new double[3];
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double[] getNotas() {
		return notas;
	}

	//Será necessário validação no futuro.
	public void setNotas(double[] notas) {
		this.notas = notas;
	}
	
}//class Disciplina

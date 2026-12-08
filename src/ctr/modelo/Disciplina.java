package ctr.modelo;

public class Disciplina {

	private String nome;
	private double[] notas;
	
	public Disciplina() {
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

	public void setNotas(double[] notas) {
		this.notas = notas;
	}
	
}//class Disciplina

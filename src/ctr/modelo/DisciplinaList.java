package ctr.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DisciplinaList implements Lista {

	private List<Disciplina> disciplinaList;
	
	public DisciplinaList() {
		disciplinaList = new ArrayList<>();
	}

	@Override
	public boolean adicionar(Disciplina disciplina) {

		//Método add já retorna boolean.
		return disciplinaList.add(disciplina);
	}

	@Override
	public boolean atualizar(Disciplina disciplina) {
		
		Optional<Disciplina> resultado = pesquisar(disciplina);
		
		if (resultado.isPresent()) {
			
			//Se encontrou a disciplina. 
			//Tira ela do Optional e faz o set das notas. 
			
			Disciplina disciplinaEncontrada = resultado.get();
			
			//Faz a atualização da disciplina encontrada com as notas para a atualização.
			disciplinaEncontrada.setNotas(disciplina.getNotas());
		
			return true;
		}
		
		return false;
	}

	@Override
	public Optional<Disciplina> pesquisar(Disciplina disciplina) {
		
		return pesquisar(disciplina.getNome());
	}

	@Override
	public Optional<Disciplina> pesquisar(String nome) {

		for (Disciplina disciplina : disciplinaList) {
			
			if (disciplina.getNome().equalsIgnoreCase(nome)) {
				
				return Optional.of(disciplina);
			}
		}
		
		return Optional.empty();
	}

	
}//class DisciplinaList

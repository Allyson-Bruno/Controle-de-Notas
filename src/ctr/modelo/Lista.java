package ctr.modelo;

import java.util.Optional;

public interface Lista {

		/**
		* Adiciona a disciplina na lista.
		*/
		boolean adicionar(Disciplina disciplina);

		/**
		* Atualiza os dados da disciplina na lista. A disciplina é pesquisada pelo nome.
		* Retorna true se os dados foram atualizados e false se a disciplina não estiver na lista.
		*/
		
		boolean atualizar(Disciplina disciplina);
		
		/**
		* Verifica se disciplina está presente na lista.
		* Retorna a disciplina se ela estiver cadastrada na lista.
		*/
		
		Optional<Disciplina> pesquisar(Disciplina disciplina);
		
		/**
		* Pesquisa pelo nome da disciplina na lista.
		* Retorna a disciplina se o seu nome estiver cadastrado na lista.
		*/
		
		Optional<Disciplina> pesquisar(String nome);
	
}//interface Lista

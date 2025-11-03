package entidades;

import java.util.ArrayList;

public class Acervo{
	
	private ArrayList<String> livros;
	
	public Acervo(){
		this.livros = new ArrayList<String>();
	}
	
	public void adicionarLivro(Livro novoLivro) {
		String novoTitulo = novoLivro.toString();
		this.livros.add(novoTitulo);
		System.out.println("Titulo "+novoLivro.getTitulo()+" adicionado ao acervo.");
	}
	
	public void excluirLivro(int id){
		try {
			if(id <= livros.size()){
				id -= 1;
				this.livros.remove(id);
				System.out.println("Titulo excluido do acervo.");
				}else {
					System.out.println("Titulo não encontrado.");
				}
		} catch (Exception e) {
			
		}
	}
	
	public void consultarLivro(int id){
		try {
			if(id <= livros.size()){
				id -= 1;
				System.out.println(livros.get(id));
				}else {
					System.out.println("Titulo não encontrado.");
				}
		} catch (Exception e) {
			
		}
	}
	
	public void consultarAcervo() {
		System.out.println("-------- Acervo de Livros --------");
		for(String livo: livros){
			System.out.println("- "+livo);
		}
		System.out.println("Contem "+livros.size()+" livros");
		System.out.println("----------------");
	}	
}

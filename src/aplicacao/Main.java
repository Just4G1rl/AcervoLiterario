package aplicacao;

import java.util.Scanner;

import entidades.Acervo;
import entidades.Comandos;
import entidades.Livro;

public class Main {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		Comandos comando = new Comandos();
		Acervo acervo = new Acervo();
		int navegador = 0;
		String titulo = "";
		int id = 0;
		//Inicio programa.
		System.out.println("____Acervo Literario____");
		comando.menu();
		while(navegador != 6) {
			System.out.println("Informe o número corespondente ao que deseja fazer:");
			navegador = scanner.nextInt();
			scanner.nextLine();
			switch (navegador) {
			case 1:
				System.out.println("Informe o titulo do livro a ser adicionado: ");
				titulo = scanner.nextLine();
				System.out.println("Informe o genero do livro: ");
				String genero = scanner.nextLine();
				scanner.nextLine();
				Livro novoLivro = new Livro(titulo, genero);
				acervo.adicionarLivro(novoLivro);
				break;
			case 2:
				System.out.println("Informe o id do livro a ser excluido: ");
				id = scanner.nextInt();
				acervo.excluirLivro(id);
			case 3:
				acervo.consultarAcervo();
				break;
			case 4:
				System.out.println("Informe o id do livro a ser consultado: ");
				id = scanner.nextInt();
				acervo.consultarLivro(id);
				break;
			case 5:
				comando.menu();
				break;
			case 6:
				System.out.println("Acervo encerrado");
				break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + navegador);
			}
		}
		scanner.close();	
	}
}

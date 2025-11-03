package entidades;

import java.util.concurrent.atomic.AtomicInteger;

public class Livro {
	private static final AtomicInteger PROXIMO_ID = new AtomicInteger(1);
	
	private String titulo;
	private String genero;
	private final int ID;
	
	//Constructor
	public Livro (String titulo, String genero){
		this.ID = PROXIMO_ID.getAndIncrement();
		this.titulo = titulo.trim();
		this.genero = genero.trim().toLowerCase();
	}
	public int getID() {
		return ID;
	}
	public String getTitulo() {
		return titulo;
	}
	public String getGenero() {
		return genero;
	}
	@Override
    public String toString() {
        return "Livro [ID="+ID+", Titulo="+titulo+", Genero="+genero+"]";
    }
	
	
}

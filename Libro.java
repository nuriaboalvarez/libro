
public class Libro {

    private String autor;
    private String titulo;

    public Libro(String autorLibro, String tituloLibro) {
        autor = autorLibro;
        titulo = tituloLibro;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public void imprimirAutor() {
        System.out.println("Autor: " + autor);
    }
    
    public void imprimirTitulo() {
        System.out.println("Título: " + titulo);
    }
}

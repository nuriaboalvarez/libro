
public class Libro {

    private String autor;
    private String titulo;
    private int numeroPaginas;

    public Libro(String autorLibro, String tituloLibro, int numeroDePaginas) {
        autor = autorLibro;
        titulo = tituloLibro;
        numeroPaginas = numeroDePaginas;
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
    
    public int getNumeroPaginas() {
        return numeroPaginas;
    }
    
    public void imprimirDetalles() {
        System.out.println("--- Detalles del libro ---");
        System.out.println("Autor: " + autor);
        System.out.println("Título: " + titulo);
        System.out.println("Páginas: " + numeroPaginas);
    }
    
    public String getDetalles() {
        return "Autor: " + autor + " / Título: " + titulo + " / Páginas: " + numeroPaginas;
    }
}

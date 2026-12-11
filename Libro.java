
public class Libro {

    private String autor;
    private String titulo;
    private int numeroPaginas;
    private String numeroReferencia;

    public Libro(String autorLibro, String tituloLibro, int numeroDePaginas) {
        autor = autorLibro;
        titulo = tituloLibro;
        numeroPaginas = numeroDePaginas;
        numeroReferencia = "";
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
        if (numeroReferencia.length() >= 3) {
            System.out.println("Detalles del libro// Autor: " + autor + ". Título: " + titulo + ". Páginas: " + numeroPaginas + " / Nº Referencia: " + numeroReferencia);
        }
        else {
             System.out.println("Detalles del libro// Autor: " + autor + ". Título: " + titulo + ". Páginas: " + numeroPaginas + " / Nº Referencia: --");
        }
    }
    
    public String getDetalles() {
        if (numeroReferencia.length() >= 3) {
            return "Autor: " + autor + " / Título: " + titulo + " / Páginas: " + numeroPaginas + " / Nº Referencia: " + numeroReferencia;
        }
        else {
            return "Autor: " + autor + " / Título: " + titulo + " / Páginas: " + numeroPaginas + " / Nº Referencia: --";
        }
    }
    
    public String getNumeroReferencia() {
        return numeroReferencia;
    }
    
    public void setNumeroReferencia(String numeroDeReferencia) {
        if (numeroDeReferencia.length() >= 3) {
            numeroReferencia = numeroDeReferencia;
        }
        else {
            System.out.println("¡¡Error!! Tiene que tener mínimo una longitud de 3 cifras.");
        }
    }
}

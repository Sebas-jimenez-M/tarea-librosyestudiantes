package libros;


public class libro {
    private String titulo;
    private int año;
    private String autor;
    
    int akulib = 0 ;

    public libro(String titulo, int año, String autor) {
        this.titulo = titulo;
        this.año = año;
        this.autor = autor;
  
        akulib ++;
    }

    
    
    public String getTitulo() {
        return titulo;
    }

    public int getAño() {
        return año;
    }

    public String getAutor() {
        return autor;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAkulib() {
        return akulib;
    }
    
    
}

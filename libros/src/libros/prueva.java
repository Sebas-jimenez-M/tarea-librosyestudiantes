package libros;

public class prueva {
    public static void main(String[] args) {
        biblioteca miBiblioteca = new biblioteca(6);
        
        libro libro3 = new libro("Coraline",2002,"Neil Gaiman");
        libro libro4 = new libro ("20,000 lenguas para un viaje submarino",1869,"Julio berne");
        libro libro5 = new libro ("Los hijos del capitán Grant",1968,"Julio berne");
        
       
        libro libro1 = new libro("Cien años de soledad", 1967,"Gabriel García Márquez");
        libro libro2 = new libro("El señor de los anillos",1954,"J.R.R. Tolkien");

        miBiblioteca.agregarLibro(libro1);
        miBiblioteca.agregarLibro(libro2);
        miBiblioteca.agregarLibro(libro3);
        miBiblioteca.agregarLibro(libro4);
        miBiblioteca.agregarLibro(libro5);

        
        miBiblioteca.mostrarLibros();
        
        
        
    }
    
}

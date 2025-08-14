package libros;



public class biblioteca {
    

    private libro[] libro = new libro[10];
    private String name ;
   public static int count;

    public biblioteca(String name,libro libro) {
        this.name = name;
        this.libro[0]=libro;
        count =+1;
    }
    
    

    public libro[] getLibros() {
        return libro;
    }

    public String getName() {
        return name;
    }

    public void setLibros(libro[] libros) {
        this.libro = libros;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    
    public void setlibro(libro libro){
    this.libro[count] = libro;
    count=+1;
    }

 
    
    }

  


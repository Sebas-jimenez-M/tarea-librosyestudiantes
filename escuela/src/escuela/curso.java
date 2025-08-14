
package escuela;


public class curso {
    private String nombre;
    private String codigo;
    private List<estudiante> estudiantes;

    public Curso(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.estudiantes = new ArrayList<estudiante>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void agregarEstudiante(estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public double calcularPromedioGeneral() {
        if (estudiantes.isEmpty()) {
            return 0.0;
        }
        
        double suma = 0.0;
        for (estudiante estudiante : estudiantes) {
            suma += estudiante.getPromedio();
        }
        return suma / estudiantes.size();
    }

    public void mostrarInformacionCurso() {
        System.out.println("\nEstudiantes en " + nombre + ":");
        for (estudiante estudiante : estudiantes) {
            System.out.println("- " + estudiante.mostrarInformacion());
        }
        System.out.println("Promedio general del curso: " + calcularPromedioGeneral());
    }
}

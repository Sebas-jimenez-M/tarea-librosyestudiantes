
package escuela;


public class estudiante {
    private String nombre;
    private String matricula;
    private double promedio;
    private static int totalEstudiantes = 0;

    public estudiante(String nombre, String matricula, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
        totalEstudiantes++;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public static int getTotalEstudiantes() {
        return totalEstudiantes;
    }

    public String mostrarInformacion() {
        return nombre + " (" + matricula + ") - Promedio: " + promedio;
    }
}
